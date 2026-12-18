package taller_reparacion;

import java.math.BigDecimal;

public class DetallePresupuesto {
    private Repuesto repuesto;
    private Integer cantidad;
    private BigDecimal precio;

    //Metodo constructor para crear
    public DetallePresupuesto(Repuesto repuesto, Integer cantidad){

        if(repuesto == null || cantidad == null){
            throw new IllegalArgumentException("Todos los campos deben estar completos");
        }

        this.repuesto = repuesto;
        this.cantidad = cantidad;
        this.precio = repuesto.getPrecioUnitario();
    }
    
    //Metodo constructor para recuperar
    public DetallePresupuesto(Repuesto repuesto, Integer cantidad, BigDecimal precio) {
    if (repuesto == null || cantidad == null || precio == null) {
        throw new IllegalArgumentException("Todos los campos deben estar completos");
    }

    this.repuesto = repuesto;
    this.cantidad = cantidad;
    this.precio = precio;
}

    //SETTERS Y GETTERS
    public Repuesto getRepuesto (){
        return repuesto;
    }

    public int getCantidad(){
        return cantidad;
    }

    public BigDecimal getPrecio(){
        return precio;
    }

   //METODOS
   public BigDecimal calcularSubtotalRepuestos(){
        BigDecimal totalRepuestos = precio.multiply(BigDecimal.valueOf(cantidad));    

        return totalRepuestos;
   }

   @Override 
   public String toString(){
        return "{\n" + 
            "REPUESTO=" + repuesto + "\n" + 
            "CANTIDAD= " + cantidad + "\n" +
            "PRECIO UNITARIO= " + precio + "\n" +
            "}";
   }
}
