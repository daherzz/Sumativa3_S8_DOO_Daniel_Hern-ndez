package model;


public class Proveedor extends Entidad {
    
    /**
    * Representa un proveedor de la empresa.
    * 
    * Extiende la clase Entidad y añade el atributo rubro,
    * que indica el tipo de servicio o producto que ofrece.
    */
    
    private String rubro;

    public Proveedor(String nombre, String ciudad, String region, String rubro ) {
        super(nombre, ciudad, region);
        this.rubro = rubro;
    }

    public String getRubro() {
        return rubro;
    }

    public void setRubro(String rubro) {
        this.rubro = rubro;
    }
    
    
    @Override
    public String mostrarResumen() {
        return "Proovedor: \n" + 
                "Nombre: " + nombre +
                "\nDireccion: \n" + 
                "Ciudad: " + ciudad + ", Region: " + region +
                "\nRubro: " + rubro + "\n";
    }
    
}