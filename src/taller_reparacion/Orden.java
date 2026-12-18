package taller_reparacion;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;

public class Orden {
    private Integer id;
    private Cliente cliente;
    private Tecnico tecnico;
    private LocalDate fechaIngreso;
    private Equipo equipo;
    private String falla;
    private ModalidadReparacion modalidadReparacion;
    private EstadoOrden estadoOrden;
    private LocalDate fechaPresupuestada;
    private LocalDate fechaAprobacion;
    private LocalDate fechaEntrega;
    private Presupuesto presupuesto;
    private Cancelacion cancelacion;

    //METODO CONSTRUCTOR PARA CREAR ORDEN
    public Orden (Integer id, Cliente cliente, Tecnico tecnico, Equipo equipo, String falla, ModalidadReparacion modalidadReparacion){

        if(id == null || id <= 0){
            throw new IllegalArgumentException("El ID debe estar completo y ser positivo");
        }
        
        if(cliente == null || tecnico == null || equipo == null || falla == null || falla.trim().isEmpty() || modalidadReparacion == null){
            throw new IllegalArgumentException("Todos los campos deben ser completos."); 
        }

        this.id = id;
        this.cliente = cliente;
        this.tecnico = tecnico;
        this.fechaIngreso = LocalDate.now();
        this.equipo = equipo;
        this.falla = falla.trim();
        this.modalidadReparacion = modalidadReparacion;
        this.estadoOrden = EstadoOrden.INGRESADA;
        this.fechaPresupuestada = null;
        this.fechaAprobacion = null;
        this.fechaEntrega = null;
        this.presupuesto = null;
        this.cancelacion = null;
    }
    
    public Orden (Cliente cliente, Tecnico tecnico, Equipo equipo, String falla, ModalidadReparacion modalidadReparacion){

        if(cliente == null || tecnico == null || equipo == null || falla == null || falla.trim().isEmpty() || modalidadReparacion == null){
            throw new IllegalArgumentException("Todos los campos deben ser completos."); 
        }

        this.cliente = cliente;
        this.tecnico = tecnico;
        this.fechaIngreso = LocalDate.now();
        this.equipo = equipo;
        this.falla = falla.trim();
        this.modalidadReparacion = modalidadReparacion;
        this.estadoOrden = EstadoOrden.INGRESADA;
        this.fechaPresupuestada = null;
        this.fechaAprobacion = null;
        this.fechaEntrega = null;
        this.presupuesto = null;
        this.cancelacion = null;
    }
    
    //METODO CONSTRUCTOR PARA COMBO BOX
    public Orden (Integer id, LocalDate fechaIngreso, String falla, ModalidadReparacion modalidadReparacion){
        if(id == null || id <= 0){
            throw new IllegalArgumentException("El campo ID no debe ser nulo y debe ser positivo."); 
        }
        
        if( fechaIngreso == null || falla == null || falla.trim().isEmpty() || modalidadReparacion == null){
            throw new IllegalArgumentException("El campo falla es obligatorio."); 
        }

        this.id = id;
        this.fechaIngreso = fechaIngreso;
        this.falla = falla.trim();
        this.modalidadReparacion = modalidadReparacion;
        this.estadoOrden = EstadoOrden.INGRESADA;
    }

    //METODO CONSTRUCTOR PARA RECUPERAR UNA ORDEN
    public Orden (int id, Cliente cliente, Tecnico tecnico, LocalDate fechaIngreso ,Equipo equipo, String falla, ModalidadReparacion modalidadReparacion, EstadoOrden estadoOrden, LocalDate fechaPresupuestada, LocalDate fechaAprobacion, LocalDate fechaEntrega, Presupuesto presupuesto, Cancelacion cancelacion){

        //NO SE VALIDAN FECHAS, PRESUPUESTO Y CANCELACION YA QUE PUEDE VENIR NULOS
        if(cliente == null || tecnico == null || equipo == null || fechaIngreso == null || falla == null || falla.trim().isEmpty() || modalidadReparacion == null || estadoOrden == null){
            throw new IllegalArgumentException("Todos los campos deben ser completos."); 
        }

        this.id = id;
        this.cliente = cliente;
        this.tecnico = tecnico;
        this.fechaIngreso = fechaIngreso;
        this.equipo = equipo;
        this.falla = falla.trim();
        this.modalidadReparacion = modalidadReparacion;
        this.estadoOrden = estadoOrden;
        this.fechaPresupuestada = fechaPresupuestada;
        this.fechaAprobacion = fechaAprobacion;
        this.fechaEntrega = fechaEntrega;
        this.presupuesto = presupuesto;
        this.cancelacion = cancelacion; 
    }
    
    //GETTERS 

    public Integer getId(){
        return id;
    }

    public Cliente getCliente(){
        return cliente;
    }

    public Tecnico getTecnico(){
        return tecnico;
    }

    public LocalDate getFechaIngreso(){
        return fechaIngreso;
    }

    public Equipo getEquipo(){
        return equipo;
    }

    public String getFalla(){
        return falla;
    }

    public ModalidadReparacion getModalidadReparacion(){
        return modalidadReparacion;
    }

    public EstadoOrden getEstadoOrden(){
        return estadoOrden;
    }

    public LocalDate getFechaPresupuestada(){
        return fechaPresupuestada;
    }

    public LocalDate getFechaAprobacion(){
        return fechaAprobacion;
    }

    public LocalDate getFechaEntrega(){
        return fechaEntrega;
    }

    public Presupuesto getPresupuesto(){
        return presupuesto;
    }

    public Cancelacion getCancelacion(){
        return cancelacion;
    }

    //METODOS

    //CREA EL PRESUPUESTO
    public void emitirPresupuesto(Integer id, Integer horasEstimadas, ArrayList<DetallePresupuesto> detallePresupuesto, LocalDate fecha){
        
        if(id == null || id <= 0){
            throw new IllegalArgumentException("El campo LEGAJO no debe ser nulo y debe ser positivo."); 
        }
        
        if(this.estadoOrden != EstadoOrden.INGRESADA){
            throw new IllegalArgumentException("Solo se puede presupuestar una orden en estado INGRESADA.");
        }

        if(fecha.isBefore(this.fechaIngreso)){
            throw new IllegalArgumentException("La fecha presupuestada no puede ser anterior a la fecha de ingreso");
        }

        BigDecimal manoDeObra = this.modalidadReparacion.calcularManoDeObra(horasEstimadas);

        Presupuesto presupuesto = new Presupuesto(horasEstimadas, detallePresupuesto, manoDeObra);

        this.presupuesto = presupuesto; //LE ASIGNA A LA ORDEN SU PRESUPUESTO
        this.estadoOrden = EstadoOrden.PRESUPUESTADA;
        this.fechaPresupuestada = fecha; //ASIGNA COMO ULTIMA FECHA DE OPERACION LA FECHA EN LA QUE SE PRESUPUESTA LA ORDEN
    }
    
    //SOBRECARGA PARA JPANEL
    public void emitirPresupuesto(Integer horasEstimadas, ArrayList<DetallePresupuesto> detallePresupuesto, LocalDate fecha){
        if(this.estadoOrden != EstadoOrden.INGRESADA){
            throw new IllegalArgumentException("Solo se puede presupuestar una orden en estado INGRESADA.");
        }

        if(fecha.isBefore(this.fechaIngreso)){
            throw new IllegalArgumentException("La fecha presupuestada no puede ser anterior a la fecha de ingreso");
        }

        BigDecimal manoDeObra = this.modalidadReparacion.calcularManoDeObra(horasEstimadas);

        Presupuesto presupuesto = new Presupuesto(horasEstimadas, detallePresupuesto, manoDeObra);

        this.presupuesto = presupuesto; //LE ASIGNA A LA ORDEN SU PRESUPUESTO
        this.estadoOrden = EstadoOrden.PRESUPUESTADA;
        this.fechaPresupuestada = fecha; //ASIGNA COMO ULTIMA FECHA DE OPERACION LA FECHA EN LA QUE SE PRESUPUESTA LA ORDEN
    }

    public void aprobarOrden(LocalDate fechaAprobacion){

        if(fechaAprobacion == null){
            throw new IllegalArgumentException("La fecha de aprobación no puede ser nula.");
        }

        if(fechaAprobacion.isBefore(this.fechaPresupuestada)){
            throw new IllegalArgumentException("La fecha de aprobacion no puede ser anterior a la fecha presupuestada.");
        }

        if(this.estadoOrden != EstadoOrden.PRESUPUESTADA){
            throw new IllegalArgumentException("Para aprobar una orden debe tener un estado de orden PRESUPUESTADA.");
        }

        ArrayList<DetallePresupuesto> repuestos = this.presupuesto.getDetallePresupuesto();

        //VALIDA LAS CONDICIONES PUESTAS EN LA FUNCION DE VALIDAR DESCUENTO DE STOCK
        for(DetallePresupuesto repuesto: repuestos){
           Repuesto repuestoObtenido = repuesto.getRepuesto();

           if(!repuestoObtenido.getEstaActivo()){
                throw new IllegalArgumentException("Todos los repuestos deben estar activos para aprobar una orden.");
           }

           repuestoObtenido.validarDescuentoStock(repuesto.getCantidad());
        }

        //EJECUTA LA ACCION DE DESCONTAR STOCK
        for(DetallePresupuesto repuesto: repuestos){
            Repuesto repuestoObtenido = repuesto.getRepuesto();

            repuestoObtenido.descontarStock(repuesto.getCantidad());
        }

        this.estadoOrden = EstadoOrden.APROBADA;
        this.fechaAprobacion = fechaAprobacion;
    }

    public void entregarOrden(LocalDate fechaEntrega){
        if(fechaEntrega == null){
            throw new IllegalArgumentException("La fecha de aprobación no puede ser nula.");
        }

        if(this.estadoOrden != EstadoOrden.APROBADA){
            throw new IllegalArgumentException("Para aprobar una orden debe tener un estado de orden PRESUPUESTADA.");
        }

        if(fechaEntrega.isBefore(this.fechaAprobacion)){
            throw new IllegalArgumentException("La fecha de entrega no puede ser anterior a la fecha de aprobación.");
        }

        this.estadoOrden = EstadoOrden.ENTREGADA;
        this.fechaEntrega = fechaEntrega;
    }

    public void cancelarOrden(MotivoCancelacion motivoCancelacion, LocalDate fechaCancelacion){
        if(this.estadoOrden == EstadoOrden.ENTREGADA || this.estadoOrden == EstadoOrden.CANCELADA){
            throw new IllegalArgumentException("La orden con el id: " + this.id + " ya fue cerrada.");
        }

        if(this.estadoOrden == EstadoOrden.APROBADA){
            ArrayList <DetallePresupuesto> detallePresupuesto = this.presupuesto.getDetallePresupuesto();

            for(DetallePresupuesto detalle : detallePresupuesto){
                Repuesto repuestoObtenido = detalle.getRepuesto();

                repuestoObtenido.restituirStock(detalle.getCantidad());
            }
        }

        this.cancelacion = new Cancelacion(motivoCancelacion, fechaCancelacion);
        this.estadoOrden = EstadoOrden.CANCELADA;
    }

    @Override
    public String toString() {
        return this.falla + " - " + " (ID: " + this.id + ")";
    }
}
