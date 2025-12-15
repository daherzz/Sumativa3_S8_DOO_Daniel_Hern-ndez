package model;

public class Empleado extends Entidad {
    
    /**
    * Representa un empleado de la empresa.
    * 
    * Extiende la clase Entidad e incorpora información laboral
    * como cargo y sueldo.
    */
    
    private String cargo;
    private int sueldo;

    public Empleado(String nombre, String ciudad, String region, String cargo, int sueldo) {
        super(nombre, ciudad, region);
        this.cargo = cargo;
        this.sueldo = sueldo;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public int getSueldo() {
        return sueldo;
    }

    public void setSueldo(int sueldo) {
        this.sueldo = sueldo;
    }
    
    @Override
    public String mostrarResumen() {
        return "Empleado: \n" + 
                "Nombre: " + nombre +
                "\nDireccion: \n" + 
                "Ciudad: " + ciudad + ", region: " + region +
                "\nCargo: " + cargo + 
                "\nSueldo: $" + sueldo + "\n";
    }
    
    
}
