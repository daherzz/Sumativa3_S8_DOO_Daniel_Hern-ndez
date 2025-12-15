package model;


public class PlantaProceso extends Entidad {
    
    /**
    * Representa una planta de proceso.
    * 
    * Extiende la clase Entidad y define la capacidad máxima
    * de procesamiento de la planta en toneladas.
    */
    
    private int capacidadPlanta; 

    public PlantaProceso(String nombre, String ciudad, String region, int capacidadPlanta) {
        super(nombre, ciudad, region);
        this.capacidadPlanta = capacidadPlanta;
    }

    public int getCapacidadPlanta() {
        return capacidadPlanta;
    }

    public void setCapacidadPlanta(int capacidadPlanta) {
        this.capacidadPlanta = capacidadPlanta;
    }
    
    @Override
    public String mostrarResumen() {
        return "Centro de Cultivo: \n" + 
                "Nombre: " + nombre +
                "\nDireccion: \n" + 
                "Ciudad: " + ciudad + ", region: " + region +
                "\nCapacidad planta: " + capacidadPlanta + "t" + "\n";
    } 
    
}
