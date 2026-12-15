class Ejemplo_if_else {
    public static void main(String[] args) {
        
        /*Declaracion de variales*/
        String estadoEstudiante = "sin calificación";
        int calificacion = 11;

        /* Ejecución de operaciones */
        if (calificacion > 5){
            estadoEstudiante = "Aprobado";
        }else{
            estadoEstudiante = "Reprobado";
        }

        System.out.println("El estudiante esta "+estadoEstudiante);
        
    }
}