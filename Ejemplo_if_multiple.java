class ejemplo_if_multiple {
    public static void main(String[] args) {
        
        /*Declaracion de variales*/
        char opcion = 'a';
        String mensaje_1 = "Excelente, has seleccionado la opción a";
        String mensaje_2 = "Excelente, has seleccionado la opción b";
        String mensaje_3 = "Excelente, has seleccionado la opción c";

        /* Ejecución de operaciones */
        if (opcion == 'a') {
            System.out.println(mensaje_1);
        }
        if (opcion == 'b') {
            System.out.println(mensaje_2);
        }
        if (opcion == 'c') {
            System.out.println(mensaje_3);  
        }
        
    }
}