package taller_reparacion.consultas_requeridas;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;

import taller_reparacion.*;

public class ConsultasRequeridas {
    
    public static void consulta1(){
        try {
            Taller taller = new Taller (); 

            Cliente cliente= taller.crearCliente(20, "Christian", "Christian@gmail.com");
            Cliente cliente2 = taller.crearCliente(30, "Santiago", "Santiago@gmail.com");
            Tecnico tecnico = taller.crearTecnico(001, "Lucas");
            Tecnico tecnico2 = taller.crearTecnico(002, "Sergio");
            Equipo equipo = new Equipo(4000, "HP", "XCX-12");
            Equipo equipo2 = new Equipo(2400, "LENOVO", "MH3");
            ReparacionEstandar modalidadEstandar = new ReparacionEstandar();

            taller.crearOrden(1, cliente, tecnico, equipo, "La pantalla no se ve bien", modalidadEstandar);
            taller.crearOrden(2, cliente2, tecnico2, equipo2, "Componentes viejos", modalidadEstandar);

            Orden ordenObtenidaPorID = taller.obtenerOrdenPorId(1);
            Orden orden2ObtenidaPorID = taller.obtenerOrdenPorId(2);

            System.out.println("\n--------------ORDENES OBTENIDAS POR ID--------------");
            System.out.println(ordenObtenidaPorID.toString());
            System.out.println("\n" + orden2ObtenidaPorID.toString());

            ArrayList<Orden> ordenesObtenidasPorCliente = taller.buscarOrdenesPorCliente(2);

            for(Orden ordenCliente : ordenesObtenidasPorCliente){
                System.out.println("\n--------------ORDENES OBTENIDAS POR CLIENTE--------------");
                System.out.println(ordenCliente.toString());
            }

            ArrayList<Orden> ordenesObtenidasPorSerie = taller.buscarOrdenesPorSerie(4000);

            for (Orden ordenSerie : ordenesObtenidasPorSerie){
                System.out.println("\n--------------ORDENES OBTENIDAS POR SERIE--------------");
                System.out.println(ordenSerie.toString());
            }

            ArrayList<Orden> ordenesObtenidasPorEstado = taller.buscarOrdenesPorEstado(EstadoOrden.INGRESADA);

            for (Orden ordenEstado : ordenesObtenidasPorEstado){
                System.out.println("\n--------------ORDENES OBTENIDAS POR ESTADO--------------");
                System.out.println(ordenEstado.toString());
                System.out.println("-----------------------------");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void consulta2() {
        try {
            Taller taller = new Taller();

            Cliente cliente = taller.crearCliente(30, "Christian", "Christian@gmail.com");
            Tecnico tecnico = taller.crearTecnico(40, "Lucas");
            Repuesto repuesto1 = taller.crearRepuesto(101, "Pantalla LED", new BigDecimal("7500"), 5);
            Repuesto repuesto2 = taller.crearRepuesto(102, "Bateria", new BigDecimal("5000"), 10);
            Equipo equipo = new Equipo(4000, "HP", "XCX-12");
            ReparacionEstandar modalidadEstandar = new ReparacionEstandar();

            taller.crearOrden(1, cliente, tecnico, equipo, "La pantalla no se ve bien", modalidadEstandar);

            ArrayList<DetallePresupuesto> detalle = new ArrayList<>();
            detalle.add(new DetallePresupuesto(repuesto1, 1));
            detalle.add(new DetallePresupuesto(repuesto2, 2));

            taller.emitirPresupuesto(1, 2, detalle, LocalDate.now());

            Presupuesto presupuestoObtenido = taller.obtenerPresupuestoDeOrden(1);

            System.out.println("\n--------------PRESUPUESTO Y DETALLE DE LA ORDEN 1--------------");
            System.out.println(presupuestoObtenido.toString());
            System.out.println("-----------------------------");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void consulta3() {
        try {
            Taller taller = new Taller();

            taller.crearRepuesto(101, "Pantalla LED", new BigDecimal("7500"), 5);
            taller.crearRepuesto(102, "Bateria", new BigDecimal("5000"), 10);
            taller.crearRepuesto(103, "Teclado", new BigDecimal("3500"), 4);

            //SE DA DE BAJA UNO DE LOS REPUESTOS PARA VERIFICAR QUE NO APAREZCA EN LOS REPUESTOS LISTADOS
            taller.eliminarRepuesto(103);

            ArrayList<Repuesto> repuestosActivos = taller.obtenerRepuestosActivos();

            System.out.println("\n--------------REPUESTOS ACTIVOS Y STOCK--------------");
            for (Repuesto repuesto : repuestosActivos) {
                System.out.println(repuesto.toString());
            }
            System.out.println("-----------------------------");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void consulta4() {
        try {
            Taller taller = new Taller();

            Cliente cliente = taller.crearCliente("Christian", "Christian@gmail.com");
            Tecnico tecnico = taller.crearTecnico(1, "Lucas");
            Repuesto repuesto = taller.crearRepuesto(101, "Pantalla LED", new BigDecimal("7500"), 10);
            ReparacionEstandar modalidadEstandar = new ReparacionEstandar();

            Equipo equipo1 = new Equipo(4000, "HP", "XCX-12");
            Equipo equipo2 = new Equipo(2400, "LENOVO", "MH3");
            Equipo equipo3 = new Equipo(3500, "DELL", "XPS");
            Equipo equipo4 = new Equipo(5100, "ASUS", "ROG");

            // ORDEN 1: QUEDA INGRESADA - NO SALE
            taller.crearOrden(1, cliente, tecnico, equipo1, "No enciende", modalidadEstandar);

            // ORDEN 2: QUEDA PRESUPUESTADA - SALE
            taller.crearOrden(2, cliente, tecnico, equipo2, "Pantalla rota", modalidadEstandar);
            ArrayList<DetallePresupuesto> detalle2 = new ArrayList<>();
            detalle2.add(new DetallePresupuesto(repuesto, 1));
            taller.emitirPresupuesto(2, 2, detalle2, LocalDate.now());

            // ORDEN 4: QUEDA APROBADA - SALE
            taller.crearOrden(3, cliente, tecnico, equipo3, "Cambio de display", modalidadEstandar);
            ArrayList<DetallePresupuesto> detalle3 = new ArrayList<>();
            detalle3.add(new DetallePresupuesto(repuesto, 1));
            taller.emitirPresupuesto(3, 1, detalle3, LocalDate.now());
            taller.aprobarOrden(3, LocalDate.now());

            // ORDEN 4: QUEDA ENTREGADA - NO SALE
            taller.crearOrden(4, cliente, tecnico, equipo4, "Limpieza general", modalidadEstandar);
            ArrayList<DetallePresupuesto> detalle4 = new ArrayList<>();
            taller.emitirPresupuesto(4, 1, detalle4, LocalDate.now());
            taller.aprobarOrden(4, LocalDate.now());
            taller.entregarOrden(4, LocalDate.now());

            ArrayList<Orden> trabajosPendientes = taller.obtenerOrdenesPendientesDeEntregaOAprobacion();

            System.out.println("\n--------------TRABAJOS PENDIENTES (APROBACION O ENTREGA)--------------");
            for (Orden orden : trabajosPendientes) {
                System.out.println(orden.toString());
            }
            System.out.println("-----------------------------");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void consulta5() {
        try {
            Taller taller = new Taller();

            Cliente cliente = taller.crearCliente("Christian", "Christian@gmail.com");
            Tecnico tecnico = taller.crearTecnico(1, "Lucas");
            Repuesto repuesto = taller.crearRepuesto(101, "Pantalla LED", new BigDecimal("7500"), 10);
            ReparacionEstandar modalidadEstandar = new ReparacionEstandar();
            ReparacionGarantia modalidadGarantia = new ReparacionGarantia("COMP-999");

            Equipo equipo1 = new Equipo(4000, "HP", "XCX-12");
            Equipo equipo2 = new Equipo(2400, "LENOVO", "MH3");
            Equipo equipo3 = new Equipo(3500, "DELL", "XPS");

            // Orden 1: ENTREGADA - SUMA 31500
            taller.crearOrden(1, cliente, tecnico, equipo1, "Pantalla rota", modalidadEstandar);
            ArrayList<DetallePresupuesto> detalle1 = new ArrayList<>();
            detalle1.add(new DetallePresupuesto(repuesto, 1));
            taller.emitirPresupuesto(1, 2, detalle1, LocalDate.now());
            taller.aprobarOrden(1, LocalDate.now());
            taller.entregarOrden(1, LocalDate.now());

            // ORDEN 2: ENTREGADA CON GARANTIA - SUMA 15000
            taller.crearOrden(2, cliente, tecnico, equipo2, "Falla de fabrica", modalidadGarantia);
            ArrayList<DetallePresupuesto> detalle2 = new ArrayList<>();
            detalle2.add(new DetallePresupuesto(repuesto, 2));
            taller.emitirPresupuesto(2, 3, detalle2, LocalDate.now());
            taller.aprobarOrden(2, LocalDate.now());
            taller.entregarOrden(2, LocalDate.now());

            // ORDEN 3: APROBADA - NO SUMA
            taller.crearOrden(3, cliente, tecnico, equipo3, "No da video", modalidadEstandar);
            ArrayList<DetallePresupuesto> detalle3 = new ArrayList<>();
            detalle3.add(new DetallePresupuesto(repuesto, 1));
            taller.emitirPresupuesto(3, 1, detalle3, LocalDate.now());
            taller.aprobarOrden(3, LocalDate.now());

            BigDecimal totalEntregado = taller.obtenerTotalDeOrdenesEntregadas();

            System.out.println("\n--------------TOTAL PRESUPUESTOS DE ORDENES ENTREGADAS--------------");
            System.out.println("Total de trabajos entregados: $" + totalEntregado);
            System.out.println("-----------------------------");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
