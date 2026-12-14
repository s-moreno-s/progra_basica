import java.io.*;

// La clase debe implementar Serializable para poder guardarse en un archivo
class Persona implements Serializable {
    private static final long serialVersionUID = 1L;

    private String nombre;
    private int edad;
 
    public Persona(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    @Override
    public String toString() {
        return nombre + " (" + edad + " años)";
    }
}

public class GuardarObjetos {
    public static void main(String[] args) {
        String archivo = "personas.dat";

        Persona[] personas = {
            new Persona("Ana", 28),
            new Persona("Luis", 35),
            new Persona("Marta", 42)
        };

        // Guardar el array en el archivo
        try (ObjectOutputStream salida = new ObjectOutputStream(new FileOutputStream(archivo))) {
            salida.writeObject(personas);
            System.out.println("Array guardado en " + archivo);
        } catch (IOException e) {
            System.err.println("Error al guardar: " + e.getMessage());
        }

        // Leer el array desde el archivo
        try (ObjectInputStream entrada = new ObjectInputStream(new FileInputStream(archivo))) {
            Persona[] leidas = (Persona[]) entrada.readObject();
            System.out.println("Array leído:");
            for (Persona p : leidas) {
                System.out.println(" - " + p);
            }
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error al leer: " + e.getMessage());
        }
    }
}
