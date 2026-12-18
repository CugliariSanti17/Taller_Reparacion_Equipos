package taller_reparacion;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.math.RoundingMode;
import java.util.Objects;

import taller_reparacion.excepciones.ElementoNoObtenido;

public class Taller {
    private ArrayList<Cliente> clientes;
    private ArrayList<Tecnico> tecnicos;
    private ArrayList<Repuesto> repuestos;
    private ArrayList<Orden> ordenes;

    //CREAR LA INSTANCIA TALLER
    public Taller(){
        this.clientes = new ArrayList<>();
        this.tecnicos = new ArrayList<>();
        this.repuestos = new ArrayList<>();
        this.ordenes = new ArrayList<>();
    }
    
    //GETTERS
    public ArrayList<Cliente> getClientes() {
        return clientes;
    }

    public ArrayList<Tecnico> getTecnicos() {
        return tecnicos;
    }

    public ArrayList<Repuesto> getRepuestos() {
        return repuestos;
    }

    public ArrayList<Orden> getOrdenes() {
        return ordenes;
    }

    //METODOS CLIENTE
    public Cliente crearCliente(String nombre, String contacto){

        Cliente nuevoCliente = new Cliente(nombre, contacto);

        this.clientes.add(nuevoCliente);
        return nuevoCliente;
    }
    
    public Cliente crearCliente(Integer id, String nombre, String contacto){
        
        Cliente cliente = obtenerClientePorId(id);

        if (cliente != null){
            throw new IllegalArgumentException("El tecnico con el legajo: " + id + " ya existe.");
        }
        
        Cliente nuevoCliente = new Cliente(id, nombre, contacto);

        this.clientes.add(nuevoCliente);
        return nuevoCliente;
    }

    public Cliente modificarCliente(Integer id, String nombre, String contacto){
        if( id == null || id <= 0){
            throw new IllegalArgumentException("El campo ID no debe ser nulo y debe ser mayor a 0"); 
        }

        Cliente clienteAModificar = obtenerClientePorId(id);

        if(clienteAModificar == null){
            throw new ElementoNoObtenido("El cliente con el id: " + id + " no existe.");
        }

        clienteAModificar.modificarDatos(nombre, contacto);

        return clienteAModificar;
    }

    public Cliente eliminarCliente(Integer id){
        if(id == null || id <= 0){
            throw new IllegalArgumentException("El campo ID no debe ser nulo y debe ser mayor a 0");
        }

         Cliente clienteAEliminar = obtenerClientePorId(id);

         if(clienteAEliminar == null){
            throw new ElementoNoObtenido("El cliente con el id: " + id + " no existe.");
        }

        clienteAEliminar.darDeBaja();

        return clienteAEliminar;
    }

    //METODOS TECNICOS
    public Tecnico crearTecnico(Integer legajo, String nombre){

        Tecnico tecnico = obtenerTecnicoPorLegajo(legajo);

        if (tecnico != null){
            throw new IllegalArgumentException("El tecnico con el legajo: " + legajo + " ya existe.");
        }
        
        Tecnico nuevoTecnico = new Tecnico (legajo, nombre);

        this.tecnicos.add(nuevoTecnico);
        return nuevoTecnico;
    }

    public Tecnico modificarTecnico(Integer legajo, String nombre){

        if(legajo == null || legajo <= 0){
            throw new IllegalArgumentException("El campo LEGAJO no debe ser nulo y debe ser mayor a 0.");
        }

        Tecnico tecnicoAModificar = obtenerTecnicoPorLegajo(legajo);

        if (tecnicoAModificar == null){
            throw new ElementoNoObtenido("El tecnico con el legajo: " + legajo + " no existe.");
        }

        tecnicoAModificar.modificarDatos(nombre);

        return tecnicoAModificar;
    }
    

    public Tecnico eliminarTecnico(Integer legajo){
        if(legajo == null || legajo <= 0){
            throw new IllegalArgumentException("El campo LEGAJO no debe ser nulo y debe ser positivo."); 
        }

         Tecnico tecnicoAEliminar = obtenerTecnicoPorLegajo(legajo);

         if (tecnicoAEliminar == null){
            throw new ElementoNoObtenido("El tecnico con el legajo: " + legajo + " no existe.");
        }

        tecnicoAEliminar.darDeBaja();

        return tecnicoAEliminar;
    }

    //METODOS REPUESTOS
    public Repuesto crearRepuesto(Integer codigo, String descripcion, BigDecimal precioUnitario, Integer stock){
        
        Repuesto repuestoObtenido = obtenerRepuestoPorCodigo(codigo);

        if(repuestoObtenido != null){
            throw new IllegalArgumentException("El repuesto con el codigo: " + codigo + " ya existe.");
        }

        Repuesto nuevoRepuesto = new Repuesto (codigo, descripcion, precioUnitario, stock);

        this.repuestos.add(nuevoRepuesto);
        return nuevoRepuesto;
    }

    public Repuesto modificarRepuesto(Integer codigo, String descripcion, BigDecimal precioUnitario){

        if(codigo == null || codigo <= 0){
            throw new IllegalArgumentException("El campo CODIGO no debe ser nulo y debe ser positivo."); 
        }

        Repuesto repuestoAModificar = obtenerRepuestoPorCodigo(codigo);

        if(repuestoAModificar == null){
            throw new ElementoNoObtenido("El repuesto con el codigo: " + codigo + " no existe.");
        }   

        repuestoAModificar.modificarDatos(descripcion, precioUnitario);
        
        return repuestoAModificar;
    }

    public Repuesto eliminarRepuesto(Integer codigo){

        if(codigo == null || codigo <= 0){
            throw new IllegalArgumentException("El campo CODIGO no debe ser nulo y debe ser positivo."); 
        }

        Repuesto repuestoAEliminar = obtenerRepuestoPorCodigo(codigo);

        if(repuestoAEliminar == null){
            throw new ElementoNoObtenido("El repuesto con el codigo: " + codigo + " no existe");
        }

        repuestoAEliminar.darDeBaja();

        return repuestoAEliminar;
    }

    //METODOS ORDEN
    public Orden crearOrden(Cliente cliente, Tecnico tecnico, Equipo equipo, String falla, ModalidadReparacion modalidadReparacion){
        
        if (cliente == null || tecnico == null || equipo == null) {
            throw new IllegalArgumentException("Cliente, técnico y equipo son obligatorios.");
        }

        if(!cliente.getEstaActivo() || !tecnico.getEstaActivo()){
            throw new IllegalArgumentException("El cliente y el tecnico debe estar activos para crear una orden."); 
        }

        for (Orden ordenObtenida: this.ordenes){
            if(ordenObtenida.getEstadoOrden() != EstadoOrden.ENTREGADA && ordenObtenida.getEstadoOrden() != EstadoOrden.CANCELADA && ordenObtenida.getEquipo().getSerie() == equipo.getSerie()){
                throw new IllegalArgumentException("Ya existe una orden en curso con ese equipo.");
            }
        }

        Orden nuevaOrden = new Orden (cliente, tecnico, equipo, falla, modalidadReparacion);

        this.ordenes.add(nuevaOrden);
        return nuevaOrden;        
    }
    
    public Orden crearOrden(Integer id, Cliente cliente, Tecnico tecnico, Equipo equipo, String falla, ModalidadReparacion modalidadReparacion){
        Orden orden = obtenerOrdenPorId(id);
        
        if(orden != null){
            throw new IllegalArgumentException("La orden con el ID: " + id + " ya existe.");
        }
        
        if (cliente == null || tecnico == null || equipo == null) {
            throw new IllegalArgumentException("Cliente, técnico y equipo son obligatorios.");
        }

        if(!cliente.getEstaActivo() || !tecnico.getEstaActivo()){
            throw new IllegalArgumentException("El cliente y el tecnico debe estar activos para crear una orden."); 
        }

        for (Orden ordenObtenida: this.ordenes){
            if(ordenObtenida.getEstadoOrden() != EstadoOrden.ENTREGADA && ordenObtenida.getEstadoOrden() != EstadoOrden.CANCELADA && ordenObtenida.getEquipo().getSerie() == equipo.getSerie()){
                throw new IllegalArgumentException("Ya existe una orden en curso con ese equipo.");
            }
        }

        Orden nuevaOrden = new Orden (id, cliente, tecnico, equipo, falla, modalidadReparacion);

        this.ordenes.add(nuevaOrden);
        return nuevaOrden;        
    }

    public Orden aprobarOrden (Integer idOrden, LocalDate fechaAprobacion){

        if(idOrden == null || idOrden <= 0){
            throw new IllegalArgumentException("El campo ID no debe ser nulo y debe ser positivo."); 
        }

        Orden ordenAAprobar = obtenerOrdenPorId(idOrden);

        if(ordenAAprobar == null){
            throw new ElementoNoObtenido("La orden con el id: " + idOrden + " no existe.");
        }

        ordenAAprobar.aprobarOrden(fechaAprobacion);

        return ordenAAprobar;
    }

    public Orden entregarOrden(Integer idOrden, LocalDate fechaEntrega){
        if(idOrden == null || idOrden <= 0){
            throw new IllegalArgumentException("El campo ID no debe ser nulo y debe ser positivo."); 
        }

        Orden ordenAEntregar = obtenerOrdenPorId(idOrden);

        if(ordenAEntregar == null){
            throw new ElementoNoObtenido("La orden con el id: " + idOrden + " no existe.");
        }
        
        ordenAEntregar.entregarOrden(fechaEntrega);

        return ordenAEntregar;
    }

    public Orden cancelarOrden (Integer id, MotivoCancelacion motivoCancelacion, LocalDate fechaCancelacion){

        if(id == null || id <= 0){
            throw new IllegalArgumentException("El campo ID no debe ser nulo y debe ser positivo."); 
        }

        if(motivoCancelacion == null){
            throw new IllegalArgumentException("El campo motivo cancelacion debe ser completo");
        }

        Orden ordenACancelar = obtenerOrdenPorId(id);

        if(ordenACancelar == null){
            throw new ElementoNoObtenido("La orden con el id: " + id + " no existe.");
        }

        ordenACancelar.cancelarOrden(motivoCancelacion, fechaCancelacion);

        return ordenACancelar;
    }

    //VALIDAR PRESUPUESTO - DESPUES ORDEN LO EMITE
    public void emitirPresupuesto(Integer idOrden, Integer horasEstimadas, ArrayList<DetallePresupuesto> detallePresupuesto, LocalDate fecha){
    
        if(idOrden == null || idOrden <= 0){
            throw new IllegalArgumentException("El campo ID no debe ser nulo y debe ser positivo."); 
        }

        if(horasEstimadas == null || fecha == null){
            throw new IllegalArgumentException("Las horas estimadas y la fecha son obligatorias."); 
        }

        if(horasEstimadas <= 0){
            throw new IllegalArgumentException("Las horas estimadas deben ser mayores a 0."); 
        }

        Orden ordenObtenida = obtenerOrdenPorId(idOrden);

        if(ordenObtenida == null){
            throw new IllegalArgumentException("La orden con el id: " + idOrden + " no existe.");
        }

        ordenObtenida.emitirPresupuesto(horasEstimadas, detallePresupuesto, fecha);
    }
    
    public void emitirPresupuesto(Orden orden, Integer horasEstimadas, ArrayList<DetallePresupuesto> detallePresupuesto, LocalDate fecha) {
        if (orden == null || horasEstimadas == null || fecha == null) {
            throw new IllegalArgumentException("Todos los campos son obligatorios.");
        }
        
        if (horasEstimadas <= 0) {
            throw new IllegalArgumentException("Las horas estimadas deben ser mayores a 0.");
        }

        orden.emitirPresupuesto(horasEstimadas, detallePresupuesto, fecha);
    }

    public Cliente obtenerClientePorId(Integer id){
        for(Cliente cliente : clientes){
            if(Objects.equals(cliente.getId(), id)){
                return cliente;
            }
        }

        return null;
    }
    
    public void cargarClientes(ArrayList<Cliente> clientesCargados) {
        this.clientes.clear();
        if (clientesCargados != null) {
            this.clientes.addAll(clientesCargados);
        }
    }

    public Tecnico obtenerTecnicoPorLegajo(Integer legajo){
        for (Tecnico tecnico : tecnicos){
            if(Objects.equals(tecnico.getLegajo(), legajo)){
                return tecnico;
            }
        }

        return null;
    }
    
    public void cargarTecnicos(ArrayList<Tecnico> tecnicosCargados) {
        this.tecnicos.clear();
        if (tecnicosCargados != null) {
            this.tecnicos.addAll(tecnicosCargados);
        }
    }
    

    public Repuesto obtenerRepuestoPorCodigo(Integer codigo){
        for(Repuesto repuesto: repuestos){
            if(Objects.equals(repuesto.getCodigo(), codigo)){
                return repuesto;
            }
        }

        return null;
    }
    
    public void cargarRepuestos(ArrayList<Repuesto> repuestosCargados) {
        this.repuestos.clear();
        if (repuestosCargados != null) {
            this.repuestos.addAll(repuestosCargados);
        }
    }

    public Orden obtenerOrdenPorId(Integer idOrden){
        for(Orden orden : ordenes){
            if(Objects.equals(orden.getId(), idOrden)){
                return orden;
            }
        }

        return null;
    }
    
    public void cargarOrdenes(ArrayList<Orden> ordenesCargadas) {
        this.ordenes.clear();
        if (ordenesCargadas != null) {
            this.ordenes.addAll(ordenesCargadas);
        }
    }

    //CONSULTAS REQUERIDAS:

    //FILTRADO DE ORDENES
    public ArrayList<Orden> buscarOrdenesPorCliente(Integer id){
        if(id == null || id <= 0){
            throw new IllegalArgumentException("El ID del cliente no puede ser nulo y debe ser positivo.");
        }

        ArrayList<Orden> resultadoClientes = new ArrayList<>();

       for (Orden orden : this.ordenes){
            if(orden.getCliente().getId().equals(id)){
                resultadoClientes.add(orden);
            }
        }

        return resultadoClientes;
    }

    public ArrayList<Orden> buscarOrdenesPorSerie(Integer serie){
        if(serie == null || serie <= 0){
            throw new IllegalArgumentException("La SERIE del equipo no puede ser nula y debe ser positiva.");
        }

        ArrayList<Orden> resultadoSeries = new ArrayList<>();

        for(Orden orden : this.ordenes){
            if(orden.getEquipo().getSerie() == serie){
                resultadoSeries.add(orden);
            }
        }

        return resultadoSeries;
    }

    public ArrayList<Orden> buscarOrdenesPorEstado(EstadoOrden estadoOrden){
        if(estadoOrden == null){
            throw new IllegalArgumentException("El ESTADO ORDEN no puede ser nulo.");
        }

        ArrayList<Orden> resultadoEstados = new ArrayList<>();

        for(Orden orden : this.ordenes){
            if(orden.getEstadoOrden() == estadoOrden){
                resultadoEstados.add(orden);
            }
        }

        return resultadoEstados;
    }

    //MOSTRAR PRESUPUESTO Y DETALLE DE ORDEN ESPECIFICA:

    public Presupuesto obtenerPresupuestoDeOrden(Integer id){
        if(id == null || id <= 0){
            throw new IllegalArgumentException("El ID del cliente no puede ser nulo y debe ser positivo.");
        }

        Orden ordenObtenida = obtenerOrdenPorId(id);

        if(ordenObtenida == null){
            throw new IllegalArgumentException("La orden con el id: " + id + " no existe.");
        }

        return ordenObtenida.getPresupuesto();
    }

    // LISTAR REPUESTOS ACTIVOS JUNTO STOCK (YA FORMAN PARTE DEL REPUESTO):

    public ArrayList<Repuesto> obtenerRepuestosActivos(){

        ArrayList<Repuesto> resultadoRepuestos = new ArrayList<>();

        for(Repuesto repuesto : this.repuestos){
            if(repuesto.getEstaActivo() == true){
                resultadoRepuestos.add(repuesto);
            }
        }

        return resultadoRepuestos;
    }

    //FILTRAR ORDENES PENDIENTES DE ENTREGA O APROBACION

    public ArrayList<Orden> obtenerOrdenesPendientesDeEntregaOAprobacion(){
        ArrayList<Orden> resultadoOrdenes = new ArrayList<>();

        for(Orden orden : this.ordenes){
            if(orden.getEstadoOrden() == EstadoOrden.PRESUPUESTADA || orden.getEstadoOrden() == EstadoOrden.APROBADA){
                resultadoOrdenes.add(orden);
            }
        }

        return resultadoOrdenes;
    }

    //OBTENER TOTAL DE TODAS LAS ORDENES ENTREGADAS:

    public BigDecimal obtenerTotalDeOrdenesEntregadas(){
        BigDecimal total = BigDecimal.ZERO;
        
        for(Orden orden : this.ordenes){
            if(orden.getEstadoOrden() == EstadoOrden.ENTREGADA){
                total = total.add(orden.getPresupuesto().getTotal());
            }
        }

        return total.setScale(2, RoundingMode.HALF_UP);
    }
}

