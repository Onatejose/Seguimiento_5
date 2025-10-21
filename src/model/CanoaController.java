package model;
import java.time.LocalDate;

public class CanoaController {

    private static final int MAX_USUARIOS = 15;
    private static final int MAX_PASAJES = 10;
    private static final double DESCUENTO_META = 20.0;
    private Usuario[] usuarios = new Usuario[MAX_USUARIOS];
    private Pasaje[] pasajes = new Pasaje[MAX_PASAJES];
    private int cantUsuarios = 0;
    private int cantPasajes = 0;

    /**
     * Registra un usuario regular en el sistema.
     *
     * Pre: El número de usuarios registrados debe ser menor al máximo permitido
     * y el documento no debe estar duplicado.
     * Pos: Se agrega un nuevo usuario regular al arreglo de usuarios si cumple las condiciones.
     *
     * @param nombre Nombre completo del usuario.
     * @param doc Documento del usuario.
     * @param email Correo electrónico del usuario.
     * @param tel Teléfono del usuario.
     * @return Un mensaje indicando si el registro fue exitoso o si ocurrió un error.
     */
    public String registrarUsuarioRegular(String nombre, String doc, String email, String tel) {
        if (cantUsuarios >= MAX_USUARIOS) {
            return "ERROR: Máximo 15 usuarios";
        }
        if (buscarUsuario(doc) != null) {
            return "ERROR: Documento duplicado";
        }
        usuarios[cantUsuarios] = new Usuario(nombre, doc, email, tel);
        cantUsuarios = cantUsuarios + 1;
        return "Usuario registrado";
    }

    /**
     * Registra un usuario premium en el sistema.
     *
     * Pre: El número de usuarios registrados debe ser menor al máximo permitido
     * y el documento no debe estar duplicado.
     * Pos: Se agrega un nuevo usuario premium al arreglo de usuarios si cumple las condiciones.
     *
     * @param nombre Nombre completo del usuario.
     * @param doc Documento del usuario.
     * @param email Correo electrónico del usuario.
     * @param tel Teléfono del usuario.
     * @param fecha Fecha de inscripción del usuario premium.
     * @param descuentoBase Descuento base asignado al usuario premium.
     * @return Un mensaje indicando si el registro fue exitoso o si ocurrió un error.
     */
    public String registrarUsuarioPremium(String nombre, String doc, String email, String tel, LocalDate fecha, double descuentoBase) {
        if (cantUsuarios >= MAX_USUARIOS) {
            return "ERROR: Máximo 15 usuarios";
        }
        if (buscarUsuario(doc) != null) {
            return "ERROR: Documento duplicado";
        }
        usuarios[cantUsuarios] = new UsuarioPremium(nombre, doc, email, tel, fecha, descuentoBase);
        cantUsuarios = cantUsuarios + 1;
        return "Usuario registrado (Premium)";
    }

    /**
     * Busca un usuario en el arreglo por su documento.
     *
     * Pre: El arreglo de usuarios puede contener usuarios registrados o estar vacío.
     * Pos: Devuelve el usuario si lo encuentra o null si no existe.
     *
     * @param documento Documento del usuario a buscar.
     * @return El objeto Usuario encontrado o null si no se encuentra.
     */
    private Usuario buscarUsuario(String documento) {
        int i = 0;
        while (i < cantUsuarios) {
            Usuario u = usuarios[i];
            if (u.getDocumento().equals(documento)) {
                return u;
            }
            i = i + 1;
        }
        return null;
    }

    /**
     * Registra un pasaje económico en el sistema.
     *
     * Pre: El número de pasajes registrados debe ser menor al máximo permitido.
     * Pos: Se agrega un nuevo pasaje económico al arreglo de pasajes si hay espacio disponible.
     *
     * @param aerolinea Nombre de la aerolínea.
     * @param numVuelo Número del vuelo.
     * @param cs Ciudad de salida.
     * @param cl Ciudad de llegada.
     * @param fecha Fecha de salida.
     * @param kms Cantidad de kilómetros del vuelo.
     * @param grupo Grupo de abordaje del pasajero.
     * @return Un mensaje indicando si el pasaje fue registrado o si ocurrió un error.
     */
    public String registrarPasajeEconomico(String aerolinea, String numVuelo, String cs, String cl, LocalDate fecha, int kms, int grupo) {
        if (cantPasajes >= MAX_PASAJES) {
            return "ERROR: Máximo 10 pasajes";
        }
        pasajes[cantPasajes] = new Pasaje(aerolinea, numVuelo, cs, cl, fecha, kms, grupo);
        cantPasajes = cantPasajes + 1;
        return "Pasaje registrado";
    }

    /**
     * Registra un pasaje ejecutivo en el sistema.
     *
     * Pre: El número de pasajes registrados debe ser menor al máximo permitido.
     * Pos: Se agrega un nuevo pasaje ejecutivo al arreglo de pasajes si hay espacio disponible.
     *
     * @param aerolinea Nombre de la aerolínea.
     * @param numVuelo Número del vuelo.
     * @param cs Ciudad de salida.
     * @param cl Ciudad de llegada.
     * @param fecha Fecha de salida.
     * @param kms Cantidad de kilómetros del vuelo.
     * @param silla Código de la silla asignada.
     * @return Un mensaje indicando si el pasaje fue registrado o si ocurrió un error.
     */
    public String registrarPasajeEjecutivo(String aerolinea, String numVuelo, String cs, String cl, LocalDate fecha, int kms, String silla) {
        if (cantPasajes >= MAX_PASAJES) {
            return "ERROR: Máximo 10 pasajes";
        }
        pasajes[cantPasajes] = new Pasaje(aerolinea, numVuelo, cs, cl, fecha, kms, silla);
        cantPasajes = cantPasajes + 1;
        return "Pasaje registrado";
    }

    /**
     * Busca un pasaje en el arreglo según aerolínea, número de vuelo y fecha.
     *
     * Pre: El arreglo de pasajes puede contener registros o estar vacío.
     * Pos: Devuelve el pasaje si lo encuentra o null si no existe.
     *
     * @param aerolinea Nombre de la aerolínea.
     * @param numVuelo Número de vuelo.
     * @param fecha Fecha de salida del vuelo.
     * @return El objeto Pasaje encontrado o null si no se encuentra.
     */
    private Pasaje buscarPasaje(String aerolinea, String numVuelo, LocalDate fecha) {
        int i = 0;
        while (i < cantPasajes) {
            Pasaje p = pasajes[i];
            if (p.getAerolinea().equals(aerolinea) && p.getNumeroVuelo().equals(numVuelo) && p.getFechaSalida().equals(fecha)) {
                return p;
            }
            i = i + 1;
        }
        return null;
    }

    /**
     * Realiza una reserva entre un usuario y un pasaje, generando un resumen.
     *
     * Pre: Deben existir usuarios y pasajes previamente registrados en el sistema.
     * Pos: Si ambos existen, se crea una reserva y se acumula el valor en el usuario.
     *
     * @param docUsuario Documento del usuario que realiza la reserva.
     * @param aerolinea Nombre de la aerolínea del vuelo.
     * @param numVuelo Número del vuelo.
     * @param fecha Fecha de salida del vuelo.
     * @return Un mensaje con el resumen de la reserva o un error si no se encuentra usuario o pasaje.
     */
    public String reservarYObtenerResumen(String docUsuario, String aerolinea, String numVuelo, LocalDate fecha) {
        Usuario u = buscarUsuario(docUsuario);
        if (u == null) {
            return "ERROR: Usuario no encontrado";
        }
        Pasaje p = buscarPasaje(aerolinea, numVuelo, fecha);
        if (p == null) {
            return "ERROR: Pasaje no encontrado";
        }
        Reserva r = new Reserva(u, p);
        u.acumularCompra(r.getTotalPagar());
        return r.resumen();
    }

    /**
     * Devuelve una lista en formato texto de todos los usuarios registrados.
     *
     * Pre: Puede haber usuarios registrados o no.
     * Pos: Retorna un listado formateado o un mensaje indicando que no hay usuarios.
     *
     * @return Un String con el listado de usuarios o "(sin usuarios)" si no hay registros.
     */
    public String desplegarUsuarios() {
        if (cantUsuarios == 0) {
            return "(sin usuarios)";
        }
        String s = "";
        int i = 0;
        while (i < cantUsuarios) {
            Usuario u = usuarios[i];
            String tipo;
            if (u.esPremium()) {
                tipo = "Premium (" + u.obtenerDescuentoActual() + "%)";
            } else {
                tipo = "Regular";
            }
            s = s + "- " + u.getNombreCompleto() + " | Doc: " + u.getDocumento() + " | " + tipo + "\n";
            i = i + 1;
        }
        return s;
    }

    /**
     * Cuenta los usuarios premium cuyo descuento actual es mayor que el descuento base (20%).
     *
     * Pre: Deben existir usuarios registrados en el sistema.
     * Pos: Se devuelve el número de usuarios premium que cumplen la condición.
     *
     * @return Número de usuarios premium con descuento superior al base.
     */
    public int contarPremiumConDescuentoSuperiorABase() {
        int conteo = 0;
        int i = 0;
        while (i < cantUsuarios) {
            Usuario u = usuarios[i];
            if (u.esPremium()) {
                double descuentoActual = u.obtenerDescuentoActual();
                if (descuentoActual > DESCUENTO_META) {
                    conteo = conteo + 1;
                }
            }
            i = i + 1;
        }
        return conteo;
    }
}
