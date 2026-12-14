import java.io.*;
import java.util.ArrayList;

// La clase debe implementar Serializable para poder guardarse en un archivo
class Mascota implements Serializable {
    private static final long serialVersionUID = 1L;

    private String nombre;
    private int edad;
    private String especie;

    public Mascota(String nombre, int edad, String especie) {
        this.nombre = nombre;
        this.edad = edad;
        this.especie = especie;
    }

    public String getNombre() { return nombre; }
    public int getEdad() { return edad; }
    public String getEspecie() { return especie; }

    @Override
    public String toString() {
        return nombre + " - " + especie + " (" + edad + " años)";
    }
}

public class GuardarMascotas {
    public static void main(String[] args) {
        String archivo = "mascotas.dat";

        ArrayList<Mascota> mascotas = new ArrayList<>();
        mascotas.add(new Mascota("Firulais", 5, "Perro"));
        mascotas.add(new Mascota("Michi", 3, "Gato"));
        mascotas.add(new Mascota("Piolín", 2, "Canario"));

        // Guardar el ArrayList en el archivo
        try (ObjectOutputStream salida = new ObjectOutputStream(new FileOutputStream(archivo))) {
            salida.writeObject(mascotas);
            System.out.println("Mascotas guardadas en " + archivo);
        } catch (IOException e) {
            System.err.println("Error al guardar: " + e.getMessage());
        }

        // Leer el ArrayList desde el archivo
        try (ObjectInputStream entrada = new ObjectInputStream(new FileInputStream(archivo))) {
            @SuppressWarnings("unchecked")
            ArrayList<Mascota> leidas = (ArrayList<Mascota>) entrada.readObject();
            System.out.println("Mascotas leídas:");
            for (Mascota m : leidas) {
                System.out.println(" - " + m);
            }
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error al leer: " + e.getMessage());
        }
    }
}
