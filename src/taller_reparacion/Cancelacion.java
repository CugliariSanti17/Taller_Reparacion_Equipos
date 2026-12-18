package taller_reparacion;

import java.time.LocalDate;

public class Cancelacion {
    private MotivoCancelacion motivoCancelacion;
    private LocalDate fechaCancelacion;

    //METODO CONSTRUCTOR
    public Cancelacion(MotivoCancelacion motivoCancelacion, LocalDate fechaCancelacion){
        this.motivoCancelacion = motivoCancelacion;
        this.fechaCancelacion = fechaCancelacion;
    }

    public MotivoCancelacion getMotivoCancelacion(){
        return motivoCancelacion;
    }

    public LocalDate getFechaCancelacion(){
        return fechaCancelacion;
    }

}
