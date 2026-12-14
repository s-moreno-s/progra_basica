package clases;
public class Principal {

    public static void main(String[] args) {

        /**************************************
         * Creamos un objeto de tipo Mascota *
         * ************************************/

        Mascota objMascota1 = new Mascota("Firulais", "Perro", 5);
        
        //Información de la mascota 1
        System.out.println("\nInformación de la primer mascota:");
        System.out.println("Nombre: " + objMascota1.getNombre());
        System.out.println("Especie: " + objMascota1.getEspecie());
        System.out.println("Edad: " + objMascota1.getEdad());

        /*********************************************
         * Creamos un segundo objeto de tipo Mascota *
         * *******************************************/

        Mascota objMascota2 = new Mascota("Michi", "Gato", 3);
        //Informacción de la mascota 2 
        System.out.println("\nInformación de la segunda mascota:");
        System.out.println("Nombre: " + objMascota2.getNombre());
        System.out.println("Especie: " + objMascota2.getEspecie());
        System.out.println("Edad: " + objMascota2.getEdad());
    }
}
