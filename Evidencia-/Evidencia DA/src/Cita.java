public class Cita {

    Doctor doctor;
    Paciente paciente;
    String fecha;
    String hora;

    public Cita(Doctor doctor, Paciente paciente, String fecha, String hora) {

        this.doctor = doctor;
        this.paciente = paciente;
        this.fecha = fecha;
        this.hora = hora;
    }

    public void mostrarCita() {

        System.out.println("\n=== INFORMACIÓN DE LA CITA ===");

        doctor.mostrarInformacion();
        paciente.mostrarInformacion();

        System.out.println("Fecha: " + fecha);
        System.out.println("Hora: " + hora);
    }
}