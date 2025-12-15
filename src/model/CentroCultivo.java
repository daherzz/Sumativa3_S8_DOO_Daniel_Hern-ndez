package model;


public class CentroCultivo extends Entidad {
    
    /**
    * Representa un centro de cultivo de la empresa.
    * 
    * Extiende la clase Entidad y almacena la cantidad de toneladas
    * producidas por el centro.
    */
    
    private int toneladasProducidas;

    public CentroCultivo(String nombre, String ciudad, String region, int toneladasProducidas) {
        super(nombre, ciudad, region);
        this.toneladasProducidas = toneladasProducidas;
    }

    public double getToneladasProducidas() {
        return toneladasProducidas;
    }

    public void setToneladasProducidas(int toneladasProducidas) {
        this.toneladasProducidas = toneladasProducidas;
    }
    
    @Override
    public String mostrarResumen() {
        return "Centro de Cultivo: \n" + 
                "Nombre: " + nombre +
                "\nDireccion: \n" + 
                "Ciudad: " + ciudad + ", region: " + region +
                "\nTonelas producidas: " + toneladasProducidas + " t" + "\n";
    }
    
    
    
    
    
    
}
