package taller_reparacion;

public class Equipo {
    private Integer serie; 
    private String marca;
    private String modelo;

    //Metodo constructor para crear y recuperar informacion
    public Equipo (Integer serie, String marca, String modelo){
        if(serie == null || marca == null || marca.trim().isEmpty() || modelo == null || modelo.trim().isEmpty()){
            throw new IllegalArgumentException("Todos los campos deben estar completos.");
        }

        if(serie < 0){
            throw new IllegalArgumentException("El numero de serie no debe ser negativo.");
        }

        this.serie = serie;
        this.marca = marca.trim();
        this.modelo = modelo.trim();
    }

    // GETTERS

    public String getMarca(){
        return marca;
    }

    public String getModelo(){
        return modelo;
    }

    public int getSerie(){
        return serie;
    }

    @Override
    public String toString(){
       return this.modelo + " - " + this.marca + " (Serie: " + this.serie + ")";
    }
}
