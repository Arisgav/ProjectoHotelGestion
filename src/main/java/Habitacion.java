

public class Habitacion {

    private int numeroHabitacion;
    private double precioNoche;
    private boolean disponible;
    private Cliente cliente;

    public Habitacion(int numeroHabitacion, double precioNoche) {

        this.numeroHabitacion = numeroHabitacion;
        this.precioNoche = precioNoche;
        this.disponible = true;
    }

    public void reservar(Cliente cliente) {

        if (disponible) {

            this.cliente = cliente;
            disponible = false;

            System.out.println("Habitación reservada correctamente");

        } else {

            System.out.println("La habitación ya está ocupada");
        }
    }

    public int getNumeroHabitacion() {
        return numeroHabitacion;
    }

    public double getPrecioNoche() {
        return precioNoche;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public Cliente getCliente() {
        return cliente;
    }
}