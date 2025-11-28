package ejercicio3.pkg27;

/**
 * Sub clase Empleado de la super clase persona
 * Lizbeth Rodriguez Avelar
 */
public class Empleado extends Persona 
{
    private String idEmpleado;
    private double sueldoBase;

    // Constructor que llama al constructor de la superclase (Persona)
    public Empleado(String nombre, String genero, String direccion, String telefono, String idEmpleado, double sueldoBase) 
    {
        super(nombre, genero, direccion, telefono);
        this.idEmpleado = idEmpleado;
        this.sueldoBase = sueldoBase;
    }

    // Sobrescribe el método de la superclase para añadir datos de Empleado
    @Override
    public void imprimirDatos() 
    {
        super.imprimirDatos(); // Llama al método imprimirDatos de Persona
        System.out.println("--- Datos de Empleado ---");
        System.out.println("ID Empleado: " + idEmpleado);
        System.out.println("Sueldo Base: $" + sueldoBase);
        System.out.println("-------------------------\n");
    }
}
