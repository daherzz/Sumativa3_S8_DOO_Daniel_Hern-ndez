package ui;
import data.GestorEntidades;
import model.*;
import javax.swing.*;

public class SalmonttApp_Sum3 {

    public static void main(String[] args) {
        
        /**
        * Clase principal de la aplicación.
        * 
        * Permite gestionar distintas entidades de la empresa mediante un menú gráfico
        * usando JOptionPane. Desde aquí se crean y registran proveedores, empleados,
        * centros de cultivo y plantas de proceso.
        * 
        * Contiene el método main que inicia la ejecución del programa.
        */
         
        GestorEntidades gestor = new GestorEntidades();
        String[] opciones = {"Agregar Proovedor", "Agregar Empleado", "Agregar Centro de Cultivo", "Agregar Planta de Proceso", "Resumen", "Salir"};
        
        int opcion;
        
        do {

            opcion = JOptionPane.showOptionDialog(null, "Seleccione una opción", "Gestión de Entidades",

                    JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, opciones, opciones[0]);

            switch (opcion) {

                case 0: // Proveedor
                    String nombreProv = JOptionPane.showInputDialog("Ingrese nombre del proveedor:");
                    String ciudadProv = JOptionPane.showInputDialog("Ingrese ciudad: ");
                    String regionProv = JOptionPane.showInputDialog("Ingrese region: ");
                    String rubro = JOptionPane.showInputDialog("Ingrese rubro: ");
                    gestor.agregarEntidades(new Proveedor(nombreProv, ciudadProv, regionProv, rubro));
                    break;

                case 1: // Empleado
                    int sueldoEmpleado = 0;
                    boolean valido = false;
                    
                    String nombreEmpleado = JOptionPane.showInputDialog("Ingrese nombre del Empleado:");
                    String ciudadEmpleado = JOptionPane.showInputDialog("Ingrese Ciudad: ");
                    String regionEmpleado = JOptionPane.showInputDialog("Ingrese Region: ");
                    String cargoEmpleado = JOptionPane.showInputDialog("Ingrese Cargo: ");

                    while (!valido) {
                        try {
                            String sueldoTexto = JOptionPane.showInputDialog("Ingrese Sueldo:");
                            sueldoEmpleado = Integer.parseInt(sueldoTexto);
                            valido = true;
                        } catch (NumberFormatException e) {
                            JOptionPane.showMessageDialog(null, "Ingrese un número válido");
                        }
                    }

                    gestor.agregarEntidades(new Empleado(nombreEmpleado, ciudadEmpleado, regionEmpleado, cargoEmpleado, sueldoEmpleado));
                    break;
                    

                case 2: // Centro de Cultivo
                    int produccionCentro = 0;
                    boolean produccionInvalida = false;                    
                    
                    String nombreCC = JOptionPane.showInputDialog("Ingrese nombre del Centro de Cultivo:");
                    String ciudadCC = JOptionPane.showInputDialog("Ingrese Ciudad: ");
                    String regionCC = JOptionPane.showInputDialog("Ingrese Region: ");
                    
                    while (!produccionInvalida) {
                        try {
                            String produccionCC = JOptionPane.showInputDialog("Ingrese produccion del Centro (toneladas):");
                            produccionCentro = Integer.parseInt(produccionCC);
                            produccionInvalida = true;
                        } catch (NumberFormatException e) {
                            JOptionPane.showMessageDialog(null, "Ingrese un número válido");
                        }
                    }
                    
                    gestor.agregarEntidades(new CentroCultivo(nombreCC, ciudadCC, regionCC, produccionCentro));
                    break;
                    
                case 3: // Planta Proceso
                    int capacidadPlanta = 0;
                    boolean capacidadInvalida = false;                    
                    
                    String nombrePP = JOptionPane.showInputDialog("Ingrese nombre del Centro de Cultivo:");
                    String ciudadPP = JOptionPane.showInputDialog("Ingrese Ciudad: ");
                    String regionPP = JOptionPane.showInputDialog("Ingrese Region: ");
                    
                    while (!capacidadInvalida) {
                        try {
                            String capacidadPP = JOptionPane.showInputDialog("Ingrese capacidad de la Planta (toneladas):");
                            capacidadPlanta = Integer.parseInt(capacidadPP);
                            capacidadInvalida = true;
                        } catch (NumberFormatException e) {
                            JOptionPane.showMessageDialog(null, "Ingrese un número válido");
                        }
                    }
                    
                    gestor.agregarEntidades(new PlantaProceso(nombrePP, ciudadPP, regionPP, capacidadPlanta));
                    break;

                case 4: // Mostrar Resumenes
                    StringBuilder resumen = new StringBuilder();
                    for (Registrable entidad : gestor.getEntidades()) {
                        resumen.append(entidad.mostrarResumen()).append("\n");
                    }

                    JOptionPane.showMessageDialog(null, resumen.length() > 0 ? resumen.toString() : "No hay entidades registradas.");

                    break;

                default:

                    break;

            }

        } while (opcion != 5);

    }
       
    
}
