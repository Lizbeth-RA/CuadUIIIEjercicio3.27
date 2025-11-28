package ejercicio3.pkg27;

/**
 * Sub clase Cliente de la super clase persona
 * Lizbeth Rodriguez Avelar
 */
public class Cliente extends Persona 
{
    private String idCliente;
    private boolean esVIP;

    // Constructor que llama al constructor de la superclase (Persona)
    public Cliente(String nombre, String genero, String direccion, String telefono, String idCliente, boolean esVIP) 
    {
        super(nombre, genero, direccion, telefono);
        this.idCliente = idCliente;
        this.esVIP = esVIP;
    }

    // Sobrescribe el método de la superclase para añadir datos de Cliente
    @Override
    public void imprimirDatos() 
    {
        super.imprimirDatos(); // Llama al método imprimirDatos de Persona
        System.out.println("--- Datos de Cliente ---");
        System.out.println("ID Cliente: " + idCliente);
        System.out.println("Cliente VIP: " + (esVIP ? "Si" : "No"));
        System.out.println("------------------------\n");
    }
}
