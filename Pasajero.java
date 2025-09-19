// Clase Pasajero
public class Pasajero {
    private String tipoDocumento;
    private String numeroDocumento;
    private String nombresApellidos;
    private String horaPartida;
    private String horaLlegada;
    private String duracionVuelo;
    private String codigoVuelo;
    private String aerolinea;
    private double valorPasaje;
    private String claseAvion;

    // Constructor
    public Pasajero() {
    }

    // parámetros constructor
    public Pasajero(String tipoDocumento, String numeroDocumento, String nombresApellidos, String horaPartida,
                    String horaLlegada, String duracionVuelo, String codigoVuelo, String aerolinea,
                    double valorPasaje, String claseAvion) {
        this.tipoDocumento = tipoDocumento;
        this.numeroDocumento = numeroDocumento;
        this.nombresApellidos = nombresApellidos;
        this.horaPartida = horaPartida;
        this.horaLlegada = horaLlegada;
        this.duracionVuelo = duracionVuelo;
        this.codigoVuelo = codigoVuelo;
        this.aerolinea = aerolinea;
        this.valorPasaje = valorPasaje;
        this.claseAvion = claseAvion;
    }

  
    public String getTipoDocumento() { return tipoDocumento; }
    public void setTipoDocumento(String tipoDocumento) { this.tipoDocumento = tipoDocumento; }
  

    // mostrar datos
    public void mostrarDatos() {
        System.out.println("--- Datos del Pasajero ---");
        System.out.println("Tipo de Documento: " + this.tipoDocumento);
        System.out.println("Numero de Documento: " + this.numeroDocumento);
        System.out.println("Nombres y Apellidos: " + this.nombresApellidos);
        System.out.println("Hora de Partida: " + this.horaPartida);
        System.out.println("Hora de Llegada: " + this.horaLlegada);
        System.out.println("Duracion de Vuelo: " + this.duracionVuelo);
        System.out.println("Codigo de Vuelo: " + this.codigoVuelo);
        System.out.println("Aerolinea: " + this.aerolinea);
        System.out.println("Valor del Pasaje: $" + this.valorPasaje);
        System.out.println("Clase de Avion: " + this.claseAvion);
        System.out.println("--------------------------");
    }

    // aplicar descuento
    public double aplicarDescuento(boolean esFrecuente) {
        if (esFrecuente) {
            this.valorPasaje = 0.0;
            System.out.println("¡Es un Pasajero Frecuente! El pasaje ahora es gratis.");
        } else {
            System.out.println("No aplica descuento para este pasajero.");
        }
        return this.valorPasaje;
    }

    //  cancelar vuelo
    public void cancelarVuelo() {
        System.out.println("El vuelo con código " + this.codigoVuelo + " ha sido cancelado.");
    }
}