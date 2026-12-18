package taller_reparacion.excepciones;

public class ElementoInactivo extends RuntimeException{
    public ElementoInactivo(String error){
        super(error);
    }
}
