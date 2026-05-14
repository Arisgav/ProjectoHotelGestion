

public class Hotel {

    private String nombreHotel;
    private Habitacion[] habitaciones;

    public Hotel(String nombreHotel) {

        this.nombreHotel = nombreHotel;

        habitaciones = new Habitacion[3];

        habitaciones[0] = new Habitacion(101, 80);
        habitaciones[1] = new Habitacion(102, 100);
        habitaciones[2] = new Habitacion(103, 120);
    }

    public void mostrarHabitaciones() {

        System.out.println("===== HABITACIONES DISPONIBLES =====");

        for (Habitacion habitacion : habitaciones) {

            String estado;

            if (habitacion.isDisponible()) {
                estado = "Disponible";
            } else {
                estado = "Ocupada";
            }

            System.out.println(
                    "Habitación: "
                            + habitacion.getNumeroHabitacion()
                            + " | Precio: $" + habitacion.getPrecioNoche()
                            + " | Estado: "
                            + estado
            );
        }
    }

    public Habitacion buscarHabitacion(int numero) {

        for (Habitacion habitacion : habitaciones) {

            if (habitacion.getNumeroHabitacion() == numero) {
                return habitacion;
            }
        }

        return null;
    }
}