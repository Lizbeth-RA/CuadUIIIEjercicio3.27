package ejercicio3.pkg27;

/**
 * Super clase Persona
 * Lizbeth Rodriguez Avelar
 */
public class Persona 
{
    private String nombre;
    private String genero;
    private String direccion;
    private String telefono;

    // Constructor
    public Persona(String nombre, String genero, String direccion, String telefono) 
    {
        this.nombre = nombre;
        this.genero = genero;
        this.direccion = direccion;
        this.telefono = telefono;
    }

    // Método general para imprimir datos
    public void imprimirDatos() 
    {
        System.out.println("--- Datos Generales ---");
        System.out.println("Nombre: " + nombre);
        System.out.println("Genero: " + genero);
        System.out.println("Direccion: " + direccion);
        System.out.println("Telefono: " + telefono);
    }

}
