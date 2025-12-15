package data;

import java.util.ArrayList;
import model.*;


public class GestorEntidades {
    
    /**
    * Clase encargada de administrar las entidades registrables del sistema.
    * 
    * Mantiene una colección de objetos que implementan la interfaz Registrable
    * y proporciona métodos para agregarlos y obtener sus resumenes.
    */
    
    private ArrayList<Registrable> entidades;
    
    public GestorEntidades() { 
        entidades = new ArrayList<>();
    }
    
    public void agregarEntidades(Registrable entidad) {
        entidades.add(entidad);
    }
    
    public ArrayList<Registrable> getEntidades() {
        return entidades;
    }
    
    public void mostrarResumen() {
        for (Registrable entidad : entidades) {
            if (entidad instanceof model.Proveedor) {
                System.out.println("Proovedor: \n" + entidad.mostrarResumen());
            } else if (entidad instanceof model.Empleado) {
                System.out.println("Empleado: \n" + entidad.mostrarResumen());
            } else if (entidad instanceof model.CentroCultivo) {
                System.out.println("Centro de cultivo: \n" + entidad.mostrarResumen());
            } else if (entidad instanceof model.PlantaProceso){
                System.out.println("Planta de proceso \n" + entidad.mostrarResumen());
            } else {
                System.out.println("Otro dato \n" + entidad.mostrarResumen());
            }
        }
    }

    
    
    
}
