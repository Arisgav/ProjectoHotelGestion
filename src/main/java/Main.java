
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        Hotel hotel = new Hotel("Hotel Paradise");

        System.out.println("===== SISTEMA DE RESERVAS =====");

        System.out.print("Ingrese nombre del cliente: ");
        String nombre = entrada.nextLine();

        System.out.print("Ingrese cédula: ");
        String cedula = entrada.nextLine();

        Cliente cliente = new Cliente(nombre, cedula);

        System.out.println();

        hotel.mostrarHabitaciones();

        System.out.println();

        System.out.print("Seleccione número de habitación: ");
        int numero = entrada.nextInt();

        Habitacion habitacion = hotel.buscarHabitacion(numero);

        System.out.println();

        if (habitacion != null) {

            if (habitacion.isDisponible()) {

                habitacion.reservar(cliente);

                System.out.println();
                System.out.println("===== RECIBO DE RESERVA =====");

                System.out.println("Cliente: "
                        + cliente.getNombre());

                System.out.println("Cédula: "
                        + cliente.getCedula());

                System.out.println("Habitación: "
                        + habitacion.getNumeroHabitacion());

                System.out.println("Precio por noche: $"
                        + habitacion.getPrecioNoche());

                System.out.println("Estado: RESERVADA");

            } else {

                System.out.println("La habitación ya está ocupada");
            }

        } else {

            System.out.println("Habitación no encontrada");
        }

        System.out.println();
        System.out.println("===== ESTADO FINAL =====");

        hotel.mostrarHabitaciones();
    }
}