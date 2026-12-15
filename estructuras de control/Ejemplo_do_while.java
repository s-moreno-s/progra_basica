public class Ejemplo_do_while {
    public static void main(String[] args) {
        /* Declaracion de variables */
        int i = 0; 

        /* ejecución de las operaciones*/
        /* La condición se evalua al finalizar cada repetición */
        do {
            System.out.println("Valor de i al entrar al do : " + i);
            i++; // incremento de i en uno
            System.out.println("Valor de i al fin del do : " + i);
            System.out.println("-----------------------------------");
        } while (i <= 5);
    }
}