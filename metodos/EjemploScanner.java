import java.util.*;
public class EjemploScanner {
    public static void main(String[] args){ 
        
        /* Declaración de varibles */
        Scanner nuevaEntrada = new Scanner(System.in);
        String nombre = "";
        int edad = 0;

        // Pedimos al usuario que ingrese su nombre
        System.out.print("Ingrese su nombre: ");
        nombre = nuevaEntrada.nextLine();

        // Pedimos al usuario que ingrese su edad
        System.out.print("Ingrese su edad: ");
        edad = nuevaEntrada.nextInt();

        // Mostramos un mensaje con el nombre y la edad del usuario
        System.out.println("Hola " + nombre + ", tienes " + edad + " años.");

        // Cerramos el scanner
        nuevaEntrada.close();
    }
}
