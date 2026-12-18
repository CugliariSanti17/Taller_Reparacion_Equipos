package taller_reparacion;

import java.math.BigDecimal;

public class ReparacionEstandar extends ModalidadReparacion {

    private static final BigDecimal VALORHORA = new BigDecimal("12000");

    //METODO HEREDADO CON POLIMORFISMO
    @Override 
    public BigDecimal calcularManoDeObra(Integer horasEstimadas){
       BigDecimal manoDeObra = VALORHORA.multiply(BigDecimal.valueOf(horasEstimadas));

       return manoDeObra;
    }

    //GETTERS
    public BigDecimal getVALORHORA(){
        return VALORHORA;
    }
    
    @Override
    public String toString() {
        return "Estándar";
    }
}
