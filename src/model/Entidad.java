package model;


public abstract class Entidad implements Registrable {
    
    /**
    * Clase abstracta base para todas las entidades del sistema.
    * 
    * Contiene los atributos comunes como nombre, ciudad y región.
    * Implementa la interfaz Registrable, obligando a las subclases
    * a definir su propio resumen.
    */
    
    protected String nombre, ciudad, region;

    public Entidad(String nombre, String ciudad, String region) {
        this.nombre = nombre;
        this.ciudad = ciudad;
        this.region = region;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }
    
    
}