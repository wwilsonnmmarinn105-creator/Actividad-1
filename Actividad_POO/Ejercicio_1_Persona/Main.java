import java.util.ArrayList;
import java.util.Random;

public class Main {

    public static void main(String[] args) {

        // Crear lista de personas
        ArrayList<Persona> personas = new ArrayList<>();

        // Objeto para generar números aleatorios
        Random random = new Random();

        // Lista de nombres
        String[] nombres = {
            "Juan Perez",
            "Maria Gomez",
            "Carlos Rodriguez",
            "Laura Martinez",
            "Andres Hernandez",
            "Sofia Torres",
            "Daniel Ramirez",
            "Valentina Castro",
            "Felipe Moreno",
            "Camila Vargas"
        };

        // Crear 10 personas
        for (int i = 0; i < 10; i++) {

            String nombre = nombres[i];

            // Edad aleatoria entre 10 y 60
            int edad = random.nextInt(51) + 10;

            // Documento aleatorio
            String documento = String.valueOf(
                random.nextInt(90000000) + 10000000
            );

            // Crear objeto Persona
            Persona persona = new Persona(
                nombre,
                edad,
                documento
            );

            // Agregar persona a la lista
            personas.add(persona);
        }

        // Título
        System.out.println("======================================");
        System.out.println("          LISTA DE PERSONAS");
        System.out.println("======================================");

        // Recorrer ArrayList
        for (Persona persona : personas) {

            persona.mostrarInformacion();

            if (persona.esMayorDeEdad()) {

                System.out.println(
                    "Resultado: "
                    + persona.getNombre()
                    + " Es mayor de edad"
                );

            } else {

                System.out.println(
                    "Resultado: "
                    + persona.getNombre()
                    + " No es mayor de edad"
                );
            }

            System.out.println("--------------------------------------");
        }
    }
}