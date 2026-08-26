import java.util.ArrayList;
import java.util.Random;

public class Main {

    public static void main(String[] args) {

        // Crear lista de empleados
        ArrayList<Empleado> empleados = new ArrayList<>();

        Random random = new Random();

        // Nombres
        String[] nombres = {
            "Pepito Perez",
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

        // Crear 10 empleados
        for (int i = 0; i < 10; i++) {

            if (i % 2 == 0) {

                // Empleado de tiempo completo

                double salario =
                    1500000 + random.nextInt(1000001);

                long bonificacion =
                    100000 + random.nextInt(401000);

                EmpleadoTiempoCompleto empleado =
                    new EmpleadoTiempoCompleto(
                        nombres[i],
                        salario,
                        bonificacion
                    );

                empleados.add(empleado);

            } else {

                // Empleado por horas

                int horasTrabajadas =
                    20 + random.nextInt(21);

                double valorHora =
                    40000 + random.nextInt(20001);

                EmpleadoPorHoras empleado =
                    new EmpleadoPorHoras(
                        nombres[i],
                        0,
                        horasTrabajadas,
                        valorHora
                    );

                empleados.add(empleado);
            }
        }

        // Mostrar información
        System.out.println(
            "=========================================="
        );

        System.out.println(
            "          SISTEMA DE EMPLEADOS"
        );

        System.out.println(
            "=========================================="
        );

        // Recorrer lista
        for (int i = 0; i < empleados.size(); i++) {

            Empleado empleado = empleados.get(i);

            System.out.println(
                "\nEmpleado " + (i + 1)
            );

            System.out.println(
                "Nombre: " + empleado.getNombre()
            );

            System.out.printf(
                "Salario Actual: $%,.0f%n",
                empleado.calcularSalario()
            );

            // Verificar tipo de empleado
            if (empleado instanceof EmpleadoPorHoras) {

                EmpleadoPorHoras empleadoHoras =
                    (EmpleadoPorHoras) empleado;

                System.out.println(
                    "Cantidad horas trabajadas: "
                    + empleadoHoras.getHorasTrabajadas()
                );

                System.out.printf(
                    "Valor de la hora: $%,.0f%n",
                    empleadoHoras.getValorHora()
                );

            } else if (
                empleado instanceof EmpleadoTiempoCompleto
            ) {

                EmpleadoTiempoCompleto empleadoCompleto =
                    (EmpleadoTiempoCompleto) empleado;

                System.out.printf(
                    "Bonificacion: $%,d%n",
                    empleadoCompleto.getBonificacion()
                );
            }

            System.out.println(
                "------------------------------------------"
            );
        }
    }
}