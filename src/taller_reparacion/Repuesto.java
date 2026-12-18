package taller_reparacion;

import java.math.BigDecimal;

import taller_reparacion.excepciones.ElementoInactivo;

public class Repuesto {
    private Integer codigo;
    private String descripcion;
    private BigDecimal precioUnitario;
    private Integer stock;
    private boolean estaActivo;

    //METODO CONSTRUCTOR PARA CREAR REPUESTO
    public Repuesto (Integer codigo, String descripcion, BigDecimal precioUnitario, Integer stock){
        if(codigo == null){
            throw new IllegalArgumentException("El campo CODIGO no debe ser nulo."); 
        }

        if(descripcion == null || descripcion.trim().isEmpty() || precioUnitario == null || stock == null){
            throw new IllegalArgumentException("Todos los campos deben ser completos."); 
        }

        if(precioUnitario.compareTo(BigDecimal.ZERO) <= 0){
            throw new IllegalArgumentException("El campo precio debe ser mayor a 0"); 
        }

        if(stock < 0){
            throw new IllegalArgumentException("El campo stock no puede ser negativo."); 
        }

        this.codigo = codigo;
        this.descripcion = descripcion.trim();
        this.precioUnitario = precioUnitario;
        this.stock = stock;
        this.estaActivo = true;
    }
    
    //CONSTRUCTOR PARA JDIALOG
    public Repuesto (Integer codigo, String descripcion, BigDecimal precioUnitario){
        if(codigo == null){
            throw new IllegalArgumentException("El campo CODIGO no debe ser nulo."); 
        }

        if(descripcion == null || descripcion.trim().isEmpty() || precioUnitario == null){
            throw new IllegalArgumentException("Todos los campos deben ser completos."); 
        }

        if(precioUnitario.compareTo(BigDecimal.ZERO) <= 0){
            throw new IllegalArgumentException("El campo precio debe ser mayor a 0"); 
        }

        this.codigo = codigo;
        this.descripcion = descripcion.trim();
        this.precioUnitario = precioUnitario;
        this.estaActivo = true;
    }
    
    
    //METODO CONSTRUCTOR PARA RECUPERAR REPUESTO
     public Repuesto (Integer codigo, String descripcion, BigDecimal precioUnitario, Integer stock, boolean estaActivo){
        if(codigo == null){
            throw new IllegalArgumentException("El campo CODIGO no debe ser nulo."); 
        }

        if(descripcion == null || descripcion.trim().isEmpty() || precioUnitario == null || stock == null){
            throw new IllegalArgumentException("Todos los campos deben ser completos."); 
        }

        if(precioUnitario.compareTo(BigDecimal.ZERO) <= 0){
            throw new IllegalArgumentException("El campo precio debe ser mayor a 0"); 
        }

        if(stock < 0){
            throw new IllegalArgumentException("El campo stock no puede ser negativo."); 
        }

        this.codigo = codigo;
        this.descripcion = descripcion.trim();
        this.precioUnitario = precioUnitario;
        this.stock = stock;
        this.estaActivo = estaActivo;
    }

    //GETTERS

    public Integer getCodigo(){
        return codigo;
    }


    public String getDescripcion(){
        return descripcion;
    }


    public BigDecimal getPrecioUnitario(){
        return precioUnitario;
    }


    public int getStock(){
        return stock;
    }

    public boolean getEstaActivo(){
        return estaActivo;
    }

    //METODOS

    public void modificarDatos(String descripcion, BigDecimal precioUnitario){
        if(descripcion == null || descripcion.trim().isEmpty() || precioUnitario == null){
            throw new IllegalArgumentException("Todos los campos son obligatorios.");
        }

        this.descripcion = descripcion.trim();
        this.precioUnitario = precioUnitario;
    }

    public void darDeBaja(){
        if(this.estaActivo == false){
            throw new ElementoInactivo("El repuesto ya se encuentra inactivo.");
        }

        this.estaActivo = false;
    }

    public void agregarStock(Integer cantidad){
        if(!this.estaActivo){
            throw new IllegalArgumentException("No se le puede sumar stock a un repuesto inactivo.");
        }
        if(cantidad == null){
            throw new IllegalArgumentException("La cantidad no puede ser nula.");
        }

        if(cantidad <= 0){
            throw new IllegalArgumentException("La cantidad debe ser mayor a 0.");
        }
        this.stock += cantidad; 
    }

    public void restituirStock(Integer cantidad){
        if(cantidad == null || cantidad <= 0){
            throw new IllegalArgumentException("La cantidad no puede ser nula y debe ser mayor a 0.");
        }

        this.stock += cantidad;
    }

    public void descontarStock(Integer cantidad){
        validarDescuentoStock(cantidad);

        this.stock -= cantidad;
    }

    public void validarDescuentoStock(Integer cantidad){
        if(!this.estaActivo){
            throw new IllegalArgumentException("No se le puede descontar stock a un repuesto inactivo.");
        }

        if(cantidad == null || cantidad <= 0){
            throw new IllegalArgumentException("La cantidad no puede ser nula y debe ser mayor a 0.");
        }

        if(this.stock < cantidad){
            throw new IllegalArgumentException("No hay suficiente stock para descontar.");
        }
    }

    @Override
    public String toString(){
        return this.descripcion + " - " + " (Codigo: " + this.codigo+ ")";
    }
}
