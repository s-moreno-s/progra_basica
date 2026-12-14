package metodos;

public class AreaPerimetro {
    /* METODO PRINCIPAL */
    public static void main(String[] args) {
        //Declaracion de variables
        int base = 5;
        int altura = 10;
        int area = 0;
        int perimetro=0;

        // Ejecutamos procesos
        area = calcularArea();
        perimetro = calcularPerimetro();

        System.out.println("El área del rectangulo es: " + area);
        System.out.println("El perímetro del rectangulo es: " + perimetro);
    }

}
