package clases.clase_2025_10_14.Datos;

import java.util.Arrays;
import java.util.List;

public class BaseDatosEstudiantes {




    /**
     * 6 estudiantes en la base de datos.
     * @return
     */
    public static List<Estudiante> grupoDeEstudiantes(){

        /**
         * estudiantes de 2do curso
         */
        Estudiante estudiante1 = new Estudiante("Alejandro",2,6,Arrays.asList("natación", "baloncesto","voleibol"));
        Estudiante estudiante2 = new Estudiante("Juana",2,7,Arrays.asList("natación", "gimnasia","fútbol"));
        /**
         * estudiantes de 3er curso
         */
        Estudiante estudiante3 = new Estudiante("Emilia",3,8,Arrays.asList("natación", "gimnasia","aerobic"));
        Estudiante estudiante4 = new Estudiante("David",3,9,Arrays.asList("natación", "gimnasia","fútbol"));
        /**
         * estudiantes de 4o curso
         */
        Estudiante estudiante5 = new Estudiante("Sofía",4,7, Arrays.asList("natación", "baile","tenis"));
        Estudiante estudiante6 = new Estudiante("Jaime",4,9,Arrays.asList("natación", "baloncesto","béisbol","fútbol"));

        List<Estudiante> estudiantes = Arrays.asList(estudiante1,estudiante2,estudiante3,estudiante4,estudiante5,estudiante6);
        return estudiantes;
    }
}