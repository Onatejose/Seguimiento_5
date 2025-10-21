package model;
import java.time.LocalDate;

public class Pasaje {

    private String aerolinea;
    private String numeroVuelo;
    private String ciudadSalida;
    private String ciudadLlegada;
    private LocalDate fechaSalida;
    private int kilometros;
    private ClaseVuelo clase;
    private int grupoAbordaje;
    private String codigoSilla;

    /**
     * Constructor para crear un pasaje de clase económica.
     *
     * Pre: Los parámetros deben ser válidos y no nulos.
     * Pos: Se crea un objeto Pasaje con clase ECONOMICA y se asigna su grupo de abordaje.
     *
     * @param aerolinea Nombre de la aerolínea.
     * @param numeroVuelo Número del vuelo.
     * @param ciudadSalida Ciudad de salida del vuelo.
     * @param ciudadLlegada Ciudad de llegada del vuelo.
     * @param fechaSalida Fecha programada de salida.
     * @param kilometros Distancia total en kilómetros del vuelo.
     * @param grupoAbordaje Número de grupo de abordaje del pasajero.
     */
    public Pasaje(String aerolinea, String numeroVuelo, String ciudadSalida, String ciudadLlegada, LocalDate fechaSalida, int kilometros, int grupoAbordaje) {
        this.aerolinea = aerolinea;
        this.numeroVuelo = numeroVuelo;
        this.ciudadSalida = ciudadSalida;
        this.ciudadLlegada = ciudadLlegada;
        this.fechaSalida = fechaSalida;
        this.kilometros = kilometros;
        this.grupoAbordaje = grupoAbordaje;
        this.codigoSilla = null;
        this.clase = ClaseVuelo.ECONOMICA;
    }

    /**
     * Constructor para crear un pasaje de clase ejecutiva.
     *
     * Pre: Los parámetros deben ser válidos y no nulos.
     * Pos: Se crea un objeto Pasaje con clase EJECUTIVA y se asigna el código de silla.
     *
     * @param aerolinea Nombre de la aerolínea.
     * @param numeroVuelo Número del vuelo.
     * @param ciudadSalida Ciudad de salida del vuelo.
     * @param ciudadLlegada Ciudad de llegada del vuelo.
     * @param fechaSalida Fecha programada de salida.
     * @param kilometros Distancia total en kilómetros del vuelo.
     * @param codigoSilla Código de la silla asignada al pasajero.
     */
    public Pasaje(String aerolinea, String numeroVuelo, String ciudadSalida, String ciudadLlegada, LocalDate fechaSalida, int kilometros, String codigoSilla) {
        this.aerolinea = aerolinea;
        this.numeroVuelo = numeroVuelo;
        this.ciudadSalida = ciudadSalida;
        this.ciudadLlegada = ciudadLlegada;
        this.fechaSalida = fechaSalida;
        this.kilometros = kilometros;
        this.codigoSilla = codigoSilla;
        this.grupoAbordaje = 0;
        this.clase = ClaseVuelo.EJECUTIVA;
    }

    /**
     * Obtiene el nombre de la aerolínea.
     *
     * Pre: El objeto Pasaje debe estar inicializado.
     * Pos: Devuelve el nombre de la aerolínea asociada al pasaje.
     *
     * @return Nombre de la aerolínea.
     */
    public String getAerolinea() { 
        return aerolinea; 
    }

    /**
     * Obtiene el número del vuelo.
     *
     * Pre: El objeto Pasaje debe estar inicializado.
     * Pos: Devuelve el número de vuelo.
     *
     * @return Número del vuelo.
     */
    public String getNumeroVuelo() { 
        return numeroVuelo; 
    }

    /**
     * Obtiene la ciudad de salida.
     *
     * Pre: El objeto Pasaje debe estar inicializado.
     * Pos: Devuelve el nombre de la ciudad de salida.
     *
     * @return Ciudad de salida del vuelo.
     */
    public String getCiudadSalida() { 
        return ciudadSalida; 
    }

    /**
     * Obtiene la ciudad de llegada.
     *
     * Pre: El objeto Pasaje debe estar inicializado.
     * Pos: Devuelve el nombre de la ciudad de llegada.
     *
     * @return Ciudad de llegada del vuelo.
     */
    public String getCiudadLlegada() { 
        return ciudadLlegada; 
    }

    /**
     * Obtiene la fecha de salida del vuelo.
     *
     * Pre: El objeto Pasaje debe estar inicializado.
     * Pos: Devuelve la fecha de salida asociada al vuelo.
     *
     * @return Fecha de salida del vuelo.
     */
    public LocalDate getFechaSalida() { 
        return fechaSalida;
    }

    /**
     * Obtiene la distancia en kilómetros del vuelo.
     *
     * Pre: El objeto Pasaje debe estar inicializado.
     * Pos: Devuelve el número total de kilómetros del vuelo.
     *
     * @return Kilómetros del vuelo.
     */
    public int getKilometros() { 
        return kilometros;
    }

    /**
     * Obtiene la clase del vuelo (económica o ejecutiva).
     *
     * Pre: El objeto Pasaje debe estar inicializado.
     * Pos: Devuelve el tipo de clase asignada.
     *
     * @return Clase de vuelo.
     */
    public ClaseVuelo getClase() { 
        return clase; 
    }

    /**
     * Devuelve una descripción detallada del tipo de clase.
     * Si es económica, incluye el grupo de abordaje;
     * si es ejecutiva, muestra el código de silla.
     *
     * Pre: El objeto Pasaje debe estar inicializado.
     * Pos: Devuelve un texto descriptivo con detalles de la clase del pasaje.
     *
     * @return Cadena con detalles específicos del tipo de clase.
     */
    public String detalleClase() {
        if (clase == ClaseVuelo.ECONOMICA) {
            return "Grupo abordaje: " + grupoAbordaje;
        } else {
            return "Silla: " + codigoSilla;
        }
    }
}
