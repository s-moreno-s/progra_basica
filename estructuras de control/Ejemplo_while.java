public class Ejemplo_while {
    public static void main(String[] args) {
        /* Declaracion de variables */
        int i = 0; 

        /* La condición se evalúa antes de cada repetición */
        while (i < 5) {
            System.out.println("El valor de i al entrar al while es: " + i);
            i++; // Se incrementa la variable para evitar un bucle infinito
            System.out.println("El valor de i al finalizar al while es: " + i);
            System.out.println(" -------------------------------------- ");
        }
    }
}