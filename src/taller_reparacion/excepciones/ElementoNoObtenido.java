package taller_reparacion.excepciones;

public class ElementoNoObtenido extends RuntimeException {
    public ElementoNoObtenido(String error){
        super(error);
    }
}
