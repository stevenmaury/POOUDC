
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Crear objeto Scanner para entrada de datos
        Scanner scanner = new Scanner(System.in);

        // Guardar datos del pasajero
        System.out.println("--- Ingresa los datos del pasajero ---");
        
        System.out.print("Tipo de Documento: ");
        String tipoDocumento = scanner.nextLine();

        System.out.print("Numero de Documento: ");
        String numeroDocumento = scanner.nextLine();

        System.out.print("Nombres y Apellidos: ");
        String nombresApellidos = scanner.nextLine();

        System.out.print("Hora de Partida (ej. 10:00 AM): ");
        String horaPartida = scanner.nextLine();

        System.out.print("Hora de Llegada (ej. 12:00 PM): ");
        String horaLlegada = scanner.nextLine();

        System.out.print("Duracion de Vuelo (ej. 2 horas): ");
        String duracionVuelo = scanner.nextLine();

        System.out.print("Codigo de Vuelo: ");
        String codigoVuelo = scanner.nextLine();

        System.out.print("Aerolinea: ");
        String aerolinea = scanner.nextLine();

        System.out.print("Valor del Pasaje: ");
        double valorPasaje = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("Clase de Avion (ej. Airbus Industrie A320): ");
        String claseAvion = scanner.nextLine();

      
        Pasajero pasajero1 = new Pasajero(tipoDocumento, numeroDocumento, nombresApellidos,
                                        horaPartida, horaLlegada, duracionVuelo,
                                        codigoVuelo, aerolinea, valorPasaje, claseAvion);

        System.out.println("\n--- Datos cargados, mostrando el resultado ---");

      
        pasajero1.mostrarDatos();

        
        scanner.close();
    }
}