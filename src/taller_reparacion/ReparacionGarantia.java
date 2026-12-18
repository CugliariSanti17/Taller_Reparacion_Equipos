package taller_reparacion;

import java.math.BigDecimal;

public class ReparacionGarantia extends ModalidadReparacion {

    private static final BigDecimal VALORHORA = BigDecimal.ZERO;
    private String validacion;

    //METODO CONSTRUCTOR
    public ReparacionGarantia(String validacion){
        if(validacion == null || validacion.trim().isEmpty()){
            throw new IllegalArgumentException("No existe una validacion para poseer una garantia.");
        }

        this.validacion = validacion.trim();
    }


    //METODO HEREDADO CON POLIMORFISMO
    @Override 
    public BigDecimal calcularManoDeObra(Integer horasEstimadas){
        return VALORHORA;
    }

    //GETTERS
    public BigDecimal getVALORHORA(){
        return VALORHORA;
    }

    public String getValidacion(){
        return this.validacion;
    }
    
    @Override
    public String toString() {
        return "Garantía";
    }
}
