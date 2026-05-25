import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int opcion = 0;

        do {

            System.out.println("\n=== SISTEMA DE CITAS MÉDICAS ===");
            System.out.println("1. Registrar Doctor");
            System.out.println("2. Registrar Paciente");
            System.out.println("3. Crear Cita");
            System.out.println("4. Salir");
            System.out.print("Selecciona una opción: ");

            if (scanner.hasNextInt()) {

                opcion = scanner.nextInt();
                scanner.nextLine();

                switch (opcion) {

                    case 1:

                        System.out.print("Nombre del doctor: ");
                        String nombreDoctor = scanner.nextLine();

                        Doctor doctor = new Doctor(nombreDoctor);

                        System.out.println("\nDoctor registrado:");
                        doctor.mostrarInformacion();

                        break;

                    case 2:

                        System.out.print("Nombre del paciente: ");
                        String nombrePaciente = scanner.nextLine();

                        System.out.print("Edad del paciente: ");
                        int edad = scanner.nextInt();
                        scanner.nextLine();

                        Paciente paciente = new Paciente(nombrePaciente, edad);

                        System.out.println("\nPaciente registrado:");
                        paciente.mostrarInformacion();

                        break;

                    case 3:

                        System.out.println("\n=== CREAR CITA ===");

                        System.out.print("Nombre del doctor: ");
                        String doc = scanner.nextLine();

                        Doctor doctorCita = new Doctor(doc);

                        System.out.print("Nombre del paciente: ");
                        String pac = scanner.nextLine();

                        System.out.print("Edad del paciente: ");
                        int edadPac = scanner.nextInt();
                        scanner.nextLine();

                        Paciente pacienteCita = new Paciente(pac, edadPac);

                        System.out.print("Fecha de la cita: ");
                        String fecha = scanner.nextLine();

                        System.out.print("Hora de la cita: ");
                        String hora = scanner.nextLine();

                        Cita cita = new Cita(doctorCita, pacienteCita, fecha, hora);

                        System.out.println("\nCita creada:");
                        cita.mostrarCita();

                        break;

                    case 4:

                        System.out.println("Saliendo del sistema...");
                        break;

                    default:

                        System.out.println("Opción inválida.");
                }

            } else {

                System.out.println("Error: debes ingresar un número.");
                scanner.nextLine();
            }

        } while (opcion != 4);

        scanner.close();
    }
}