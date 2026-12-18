package taller_reparacion;

import taller_reparacion.excepciones.ElementoInactivo;

public class Cliente {
    private Integer id;
    private String nombre;
    private String contacto;
    private boolean estaActivo;

    
    //Metodo constructor para crear cliente
    public Cliente (String nombre, String contacto){

        if(nombre == null || nombre.trim().isEmpty() || contacto == null || contacto.trim().isEmpty()){
            throw new IllegalArgumentException("Todos los campos deben estar completos.");       
        }

        this.nombre = nombre.trim();
        this.contacto = contacto.trim();
        this.estaActivo = true;
    }

    //METODO CONSTRUCTOR PARA LOS COMBO BOX || JDIALOG
    public Cliente (Integer id, String nombre, String contacto){
        if(id == null || id <= 0){
            throw new IllegalArgumentException("El ID no debe ser nulo y debe ser positivo. "); 
        }
        
        if(nombre == null || nombre.trim().isEmpty() || contacto == null || contacto.trim().isEmpty()){
            throw new IllegalArgumentException("Todos los campos deben estar completos.");       
        }
        
        this.id = id;
        this.nombre = nombre.trim();
        this.contacto = contacto.trim();
        this.estaActivo = true;
    }
    //Metodo constructor para recuperar cliente
    public Cliente (Integer id, String nombre, String contacto, boolean estaActivo){

        if(nombre == null || nombre.trim().isEmpty() || contacto == null || contacto.trim().isEmpty()){
            throw new IllegalArgumentException("Todos los campos deben estar completos.");       
        }

        if(id == null || id <= 0){
            throw new IllegalArgumentException("El ID no debe ser nulo y debe ser positivo. "); 
        }

        this.id = id;
        this.nombre = nombre.trim();
        this.contacto = contacto.trim();
        this.estaActivo = estaActivo;
    }

    //GETTERS

    public Integer getId(){
        return id;
    }

    public String getNombre(){
        return nombre;
    }

    public String getContacto(){
        return contacto;
    }

    public boolean getEstaActivo(){
        return estaActivo;
    }

    //METODOS
    
    public void modificarDatos(String nombre, String contacto){
        if(nombre == null || nombre.trim().isEmpty()){
            throw new IllegalArgumentException("El cliente con el id: " + id + " no existe.");
        }
        
        if(contacto == null || contacto.trim().isEmpty()){
            throw new IllegalArgumentException("El contacto no debe ser nulo.");
        }

        this.nombre = nombre;
        this.contacto = contacto;
    }

    public void darDeBaja(){
        if(this.estaActivo == false){
            throw new ElementoInactivo("El cliente ya esta dado de baja.");
        }

        this.estaActivo = false;
    }

    @Override
    public String toString() {
        return this.nombre + " (ID: " + this.id + ")";
    }
}
