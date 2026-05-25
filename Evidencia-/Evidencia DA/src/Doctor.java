public class Doctor {

    String nombre;

    public Doctor(String nombre) {
        this.nombre = nombre;
    }

    public void mostrarInformacion() {
        System.out.println("Doctor: " + nombre);
    }
}