package taller_reparacion;

import taller_reparacion.excepciones.ElementoInactivo;

public class Tecnico {
    private Integer legajo;
    private String nombre;
    private boolean estaActivo;

    //METODO CONSTRUCTOR PARA CREAR TECNICO
    public Tecnico (Integer legajo, String nombre){
         if(legajo == null || legajo <= 0){
            throw new IllegalArgumentException("El campo LEGAJO no debe ser nulo y debe ser positivo."); 
        }

        if(nombre == null || nombre.trim().isEmpty()){
            throw new IllegalArgumentException("El campo nombre es obligatorio."); 
        }

        this.legajo = legajo;
        this.nombre = nombre.trim();
        this.estaActivo = true;
    }

    //METODO CONSTRUCTOR PARA RECUPERAR TECNICOS
    public Tecnico (Integer legajo, String nombre, boolean estaActivo){
         if(legajo == null || legajo <= 0){
            throw new IllegalArgumentException("El campo LEGAJO no debe ser nulo y debe ser positivo."); 
        }

        if(nombre == null || nombre.trim().isEmpty()){
            throw new IllegalArgumentException("El campo nombre es obligatorio."); 
        }

        this.legajo = legajo;
        this.nombre = nombre.trim();
        this.estaActivo = estaActivo;
    }

    //GETTERS

    public int getLegajo(){
        return legajo;
    }

    public String getNombre(){
        return nombre;
    }

    public boolean getEstaActivo(){
        return estaActivo;
    }

    //METODOS

    public void modificarDatos(String nombre){
        if(nombre == null || nombre.trim().isEmpty()){
            throw new IllegalArgumentException("Se debe pasar el parametro nombre para modificar un tecnico");
        }

        this.nombre = nombre;        
    }

    public void darDeBaja(){
        if(this.estaActivo == false){
            throw new ElementoInactivo("El tecnico ya se encuentra inactivo.");
        }

        this.estaActivo = false;
    }

    @Override
    public String toString() {
       return this.nombre + " (Legajo: " + this.legajo + ")";
    }
}
