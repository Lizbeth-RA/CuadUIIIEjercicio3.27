package ejercicio3.pkg27;

/**
 * Ejercicio 3.27 Unidad III
 * Main de pruebas
 * Lizbeth Rodriguez Avelar
 */
public class Ejercicio327 
{

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) 
    {
        // Crear un objeto Cliente
        Cliente cliente1 = new Cliente("Jesus Rodriguez", "Masculino", "Calle Mesa 635", "555-5924", "CL001", true);

        // Crear un objeto Empleado
        Empleado empleado1 = new Empleado("Carmen Ruiz", "Femenino", "Avenida Siempre Viva 14", "555-7563", "EMP05", 35000.00);

        // Llamar al método general (imprimirDatos) en cada objeto
        // El polimorfismo asegura que se llame a la versión correcta
        cliente1.imprimirDatos();
        empleado1.imprimirDatos();
    }

    
}
