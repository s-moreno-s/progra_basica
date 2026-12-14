public class EjemploSwitch {
    public static void main(String[] args) {
        /* Declaracion de variables */
        String signoZodiacal = "Acuario";

        String descripcionAcuario   = "Acuario es el signo de la innovación, las ideas originales y la visión de futuro.";
        String descripcionPiscis     = "Piscis es el signo más conectado con el mundo emocional, espiritual e imaginativo.";
        String descripcionAries     = "Aries marca el comienzo del ciclo zodiacal y simboliza el nacimiento de la energía.";

        /* Ejecucion de operaciones o lógica*/
        switch (signoZodiacal) {
            case "Acuario":
                System.out.println(descripcionAcuario);
                break;
            case "Piscis":
                System.out.println(descripcionPiscis);
                break;
            case "Aries":
                System.out.println(descripcionAries);
                break;
            default:
                System.out.println("El signo zodiacal no se encuentra");
                break;
        }
    }
}