package taller_reparacion;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;

public class Presupuesto {
    private Integer horasEstimadas;
    private ArrayList<DetallePresupuesto> detallePresupuesto;
    private BigDecimal manoDeObra;
    private BigDecimal totalRepuestos;
    private BigDecimal total;

    //Metodo constructor 
    public Presupuesto(Integer horasEstimadas, ArrayList<DetallePresupuesto> detallePresupuesto, BigDecimal manoDeObra){

        if(horasEstimadas == null || horasEstimadas <= 0){
            throw new IllegalArgumentException("Las horas estimadas deben ser mayores a 0.");
        }

        if(detallePresupuesto != null){
            Repuesto repuestoAnterior = null;

            for(DetallePresupuesto detalle : detallePresupuesto){
                Repuesto repuestoObtenido = detalle.getRepuesto();

                if(!repuestoObtenido.getEstaActivo()){
                    throw new IllegalArgumentException("El repuesto debe estar activo para incluirlo en el presupuesto.");
                }
                if(repuestoAnterior != null && repuestoObtenido.equals(repuestoAnterior)){
                    throw new IllegalArgumentException("No puede haber dos repuestos iguales en el mismo detalle de presupuesto.");
                }

                repuestoAnterior = repuestoObtenido;
            }
        }

        if(manoDeObra == null){
            throw new IllegalArgumentException("La mano de obra no puede ser nula.");
        }
        
        this.horasEstimadas = horasEstimadas;
        this.detallePresupuesto = detallePresupuesto;
        this.manoDeObra = manoDeObra;
        this.totalRepuestos = calcularTotalRepuestos();
        this.total = calcularTotalPresupuesto(this.manoDeObra);
    }

    //SETTERS Y GETTERS
    public Integer getHorasEstimadas(){
        return horasEstimadas;
    }

    public BigDecimal getManoDeObra(){
        return manoDeObra;
    }

    public BigDecimal getTotalRepuestos(){
        return totalRepuestos;
    }

    public BigDecimal getTotal(){
        return total;
    }

    public ArrayList<DetallePresupuesto> getDetallePresupuesto(){
        return detallePresupuesto;
    }

    //METODOS

    public BigDecimal calcularTotalRepuestos(){
        BigDecimal sumaTotalRepuestos = BigDecimal.ZERO;

        for (DetallePresupuesto detalle : this.detallePresupuesto){
            sumaTotalRepuestos = sumaTotalRepuestos.add(detalle.calcularSubtotalRepuestos()).setScale(2, RoundingMode.HALF_UP);
        }

        return sumaTotalRepuestos;
    }

    public BigDecimal calcularTotalPresupuesto(BigDecimal manoDeObra){
        BigDecimal sumaTotalRepuestos = calcularTotalRepuestos();

        BigDecimal totalPresupuesto = sumaTotalRepuestos.add(this.manoDeObra).setScale(2, RoundingMode.HALF_UP);

        return totalPresupuesto;
    }

    @Override 
    public String toString(){
        return "{\n" +
                "HORAS ESTIMADAS= " + horasEstimadas + "\n" +
                "DETALLE DEL PRESUPUESTO= " + detallePresupuesto + "\n" +
                "MANO DE OBRA= $" + manoDeObra + "\n" +
                "TOTAL REPUESTOS= $" + totalRepuestos + "\n" +
                "TOTAL PRESUPUESTO= $" + total + "\n" +
                "}";
    }
}
