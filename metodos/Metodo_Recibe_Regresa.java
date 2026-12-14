package metodos;

public class Metodo_Recibe_Regresa {
    /* METODO PRINCIPAL */
    public static void main(String[] args) {
        //Declaracion de variables
        int numero1 = 5;
        int numero2 = 10;
        int resultadoSuma = 0;

        // Ejecutamos procesos
        resultadoSuma = sumar(numero1, numero2);
        System.out.println("El resultado de la suma es: " + resultadoSuma);
    }

    /*METODO QUE RECIBE Y REGRESA UN RESULTADO */
    public static int sumar(int unNumeroA, int unNumeroB) {
        return unNumeroA + unNumeroB;
    }
}
