/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package taller_reparacion_conexion_bd;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import taller_reparacion.Cancelacion;
import taller_reparacion.Cliente;
import taller_reparacion.DetallePresupuesto;
import taller_reparacion.Equipo;
import taller_reparacion.EstadoOrden;
import taller_reparacion.ModalidadReparacion;
import taller_reparacion.MotivoCancelacion;
import taller_reparacion.Orden;
import taller_reparacion.Presupuesto;
import taller_reparacion.ReparacionEstandar;
import taller_reparacion.ReparacionGarantia;
import taller_reparacion.Repuesto;
import taller_reparacion.Taller;
import taller_reparacion.Tecnico;

/**
 *
 * @author User
 */
public class CargadorBD {
    
    public static void cargarTodo(Taller taller) throws SQLException {
        cargarClientes(taller);
        cargarTecnicos(taller);
        cargarRepuestos(taller);
        cargarOrdenes(taller);
    }
    
    public static void cargarClientes(Taller taller) throws SQLException {
        String sql = "SELECT id, nombre, contacto, esta_activo FROM cliente ORDER BY id ASC";
        ArrayList<Cliente> clientesBD = new ArrayList<>();

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Cliente cliente = new Cliente(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getString("contacto")
                );
                if (!rs.getBoolean("esta_activo")) {
                    cliente.darDeBaja();
                }
                clientesBD.add(cliente);
            }
        }
        taller.cargarClientes(clientesBD);
    }
    
    public static void cargarTecnicos(Taller taller) throws SQLException {
        String sql = "SELECT legajo, nombre, esta_activo FROM tecnico ORDER BY legajo ASC";
        ArrayList<Tecnico> tecnicosBD = new ArrayList<>();

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Tecnico tecnico = new Tecnico(
                    rs.getInt("legajo"),
                    rs.getString("nombre")
                );
                if (!rs.getBoolean("esta_activo")) {
                    tecnico.darDeBaja();
                }
                tecnicosBD.add(tecnico);
            }
        }
        taller.cargarTecnicos(tecnicosBD);
    }
    
    public static void cargarRepuestos(Taller taller) throws SQLException {
        String sql = "SELECT codigo, descripcion, precio_unitario, stock, esta_activo FROM repuesto ORDER BY codigo ASC";
        ArrayList<Repuesto> repuestosBD = new ArrayList<>();

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Repuesto repuesto = new Repuesto(
                    rs.getInt("codigo"),
                    rs.getString("descripcion"),
                    rs.getBigDecimal("precio_unitario"),
                    rs.getInt("stock")
                );
                if (!rs.getBoolean("esta_activo")) {
                    repuesto.darDeBaja();
                }
                repuestosBD.add(repuesto);
            }
        }
        taller.cargarRepuestos(repuestosBD);
    }
    
    public static void cargarOrdenes(Taller taller) throws SQLException {
        String sql = """
            SELECT orden.id,
                orden.id_cliente,
                orden.legajo_tecnico,
                equipo.serie AS serie_equipo,
                equipo.marca AS marca_equipo,
                equipo.modelo AS modelo_equipo,
                orden.fecha_ingreso,
                orden.falla,
                orden.tipo_modalidad,
                orden.validacion_garantia,
                orden.estado,
                orden.fecha_presupuestada,
                orden.fecha_aprobacion,
                orden.fecha_entrega,
                cancelacion.motivo_cancelacion,
                cancelacion.fecha_cancelacion
            FROM orden
            JOIN equipo ON orden.serie_equipo = equipo.serie
            LEFT JOIN cancelacion ON cancelacion.id_orden = orden.id
            ORDER BY orden.id ASC
            """;

        ArrayList<Orden> ordenesBD = new ArrayList<>();

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                int idOrden = rs.getInt("id");
                Cliente cliente = taller.obtenerClientePorId(rs.getInt("id_cliente"));
                Tecnico tecnico = taller.obtenerTecnicoPorLegajo(rs.getInt("legajo_tecnico"));

                Equipo equipo = new Equipo(
                    rs.getInt("serie_equipo"),
                    rs.getString("marca_equipo"),
                    rs.getString("modelo_equipo")
                );

                LocalDate fechaIngreso = rs.getDate("fecha_ingreso") != null ? rs.getDate("fecha_ingreso").toLocalDate() : null;
                LocalDate fechaPresupuestada = rs.getDate("fecha_presupuestada") != null ? rs.getDate("fecha_presupuestada").toLocalDate() : null;
                LocalDate fechaAprobacion = rs.getDate("fecha_aprobacion") != null ? rs.getDate("fecha_aprobacion").toLocalDate() : null;
                LocalDate fechaEntrega = rs.getDate("fecha_entrega") != null ? rs.getDate("fecha_entrega").toLocalDate() : null;

                EstadoOrden estado = EstadoOrden.valueOf(rs.getString("estado"));
                ModalidadReparacion modalidad = obtenerModalidad(rs.getString("tipo_modalidad"), rs.getString("validacion_garantia"));

                Cancelacion cancelacion = null;
                String motivoTexto = rs.getString("motivo_cancelacion");
                LocalDate fechaCancelacion = rs.getDate("fecha_cancelacion") != null ? rs.getDate("fecha_cancelacion").toLocalDate() : null;
                
                if (motivoTexto != null && fechaCancelacion != null) {
                    cancelacion = new Cancelacion(MotivoCancelacion.valueOf(motivoTexto), fechaCancelacion);
                }

                Presupuesto presupuesto = cargarPresupuestoDeOrden(con, taller, idOrden);
                
                Orden orden = new Orden(
                    idOrden, cliente, tecnico, fechaIngreso, equipo,
                    rs.getString("falla"), modalidad, estado,
                    fechaPresupuestada, fechaAprobacion, fechaEntrega,
                    presupuesto, cancelacion
                );
                ordenesBD.add(orden);
            }
        }
        taller.cargarOrdenes(ordenesBD);
    }
    
    private static Presupuesto cargarPresupuestoDeOrden(Connection conexion, Taller taller, int idOrden) throws SQLException {
        String sqlPresupuesto = "SELECT horas_estimadas, mano_de_obra FROM presupuesto WHERE id_orden = ?";

        try (PreparedStatement ps = conexion.prepareStatement(sqlPresupuesto)) {
            ps.setInt(1, idOrden);

            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return null; //no presupuestada
                }

                int horasEstimadas = rs.getInt("horas_estimadas");
                BigDecimal manoDeObra = rs.getBigDecimal("mano_de_obra");

                ArrayList<DetallePresupuesto> detalles = cargarDetallesDePresupuesto(conexion, taller, idOrden);

                return new Presupuesto(horasEstimadas, detalles, manoDeObra);
            }
        }
    }
    
    private static ArrayList<DetallePresupuesto> cargarDetallesDePresupuesto(Connection con, Taller taller, int idOrden) throws SQLException {
        String sqlDetalles = "SELECT codigo_repuesto, cantidad, precio FROM detalle_presupuesto WHERE id_orden = ?";
        ArrayList<DetallePresupuesto> detalles = new ArrayList<>();

        try (PreparedStatement ps = con.prepareStatement(sqlDetalles)) {
            ps.setInt(1, idOrden);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    int codigoRepuesto = rs.getInt("codigo_repuesto");
                    int cantidad = rs.getInt("cantidad");
                    BigDecimal precio = rs.getBigDecimal("precio");

                    Repuesto repuesto = taller.obtenerRepuestoPorCodigo(codigoRepuesto);
                    if (repuesto != null) {
                        detalles.add(new DetallePresupuesto(repuesto, cantidad, precio));
                    }
                }
            }
        }
        
        return detalles;
    }
    
    private static ModalidadReparacion obtenerModalidad(String tipoModalidad, String validacionGarantia){
        switch(tipoModalidad){
            case "ESTANDAR":
                return new ReparacionEstandar();
            case "GARANTIA":
                return new ReparacionGarantia(validacionGarantia);   
            default:
                throw new IllegalArgumentException("La modalidad debe ser ESTANDAR o GARANTÍA");
        }
    }
}
