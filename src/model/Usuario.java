package model;
import java.time.LocalDate;

public class Usuario {

    private String nombreCompleto;
    private String documento;
    private String email;
    private String telefono;
    protected boolean premium;
    protected LocalDate fechaInscripcion;
    protected double descuentoBase;

    /**
     * Constructor para crear un usuario regular.
     *
     * Pre: Los parámetros deben ser válidos y no nulos.
     * Pos: Se crea un usuario con tipo regular (no premium) y sin fecha de inscripción.
     *
     * @param nombreCompleto Nombre completo del usuario.
     * @param documento Documento de identidad del usuario.
     * @param email Correo electrónico del usuario.
     * @param telefono Número de teléfono del usuario.
     */
    public Usuario(String nombreCompleto, String documento, String email, String telefono) {
        this.nombreCompleto = nombreCompleto;
        this.documento = documento;
        this.email = email;
        this.telefono = telefono;
        this.premium = false;
        this.fechaInscripcion = null;
        this.descuentoBase = 0;
    }

    /**
     * Constructor general para crear un usuario (regular o premium).
     *
     * Pre: Los parámetros deben ser válidos y no nulos.
     * Pos: Se crea un usuario con los datos especificados, pudiendo ser premium.
     *
     * @param nombreCompleto Nombre completo del usuario.
     * @param documento Documento de identidad del usuario.
     * @param email Correo electrónico del usuario.
     * @param telefono Número de teléfono del usuario.
     * @param premium Indica si el usuario es premium.
     * @param fechaInscripcion Fecha de inscripción si es usuario premium.
     * @param descuentoBase Descuento base asignado al usuario (usado por premium).
     */
    public Usuario(String nombreCompleto, String documento, String email, String telefono,
                   boolean premium, LocalDate fechaInscripcion, double descuentoBase) {
        this.nombreCompleto = nombreCompleto;
        this.documento = documento;
        this.email = email;
        this.telefono = telefono;
        this.premium = premium;
        this.fechaInscripcion = fechaInscripcion;
        this.descuentoBase = descuentoBase;
    }

    /**
     * Obtiene el nombre completo del usuario.
     *
     * Pre: El objeto Usuario debe estar inicializado.
     * Pos: Devuelve el nombre completo registrado.
     *
     * @return Nombre completo del usuario.
     */
    public String getNombreCompleto() { 
        return nombreCompleto; 
    }

    /**
     * Obtiene el documento del usuario.
     *
     * Pre: El objeto Usuario debe estar inicializado.
     * Pos: Devuelve el número de documento del usuario.
     *
     * @return Documento de identidad del usuario.
     */
    public String getDocumento() { 
        return documento; 
    }

    /**
     * Obtiene el correo electrónico del usuario.
     *
     * Pre: El objeto Usuario debe estar inicializado.
     * Pos: Devuelve el correo asociado al usuario.
     *
     * @return Correo electrónico del usuario.
     */
    public String getEmail() { 
        return email; 
    }

    /**
     * Obtiene el número telefónico del usuario.
     *
     * Pre: El objeto Usuario debe estar inicializado.
     * Pos: Devuelve el número de teléfono registrado.
     *
     * @return Teléfono del usuario.
     */
    public String getTelefono() { 
        return telefono; 
    }

    /**
     * Indica si el usuario es premium.
     *
     * Pre: El objeto Usuario debe estar inicializado.
     * Pos: Retorna true si el usuario es premium, de lo contrario false.
     *
     * @return true si el usuario es premium, false en caso contrario.
     */
    public boolean esPremium() { 
        return premium; 
    }

    /**
     * Obtiene la fecha de inscripción del usuario premium.
     * Si el usuario es regular, puede retornar null.
     *
     * Pre: El objeto Usuario debe estar inicializado.
     * Pos: Devuelve la fecha de inscripción o null si no aplica.
     *
     * @return Fecha de inscripción del usuario o null.
     */
    public LocalDate getFechaInscripcion() { 
        return fechaInscripcion; 
    }

    /**
     * Obtiene el descuento base del usuario.
     *
     * Pre: El objeto Usuario debe estar inicializado.
     * Pos: Devuelve el valor del descuento base (0 para usuarios regulares).
     *
     * @return Descuento base del usuario.
     */
    public double getDescuentoBase() { 
        return descuentoBase; 
    }

    /**
     * Obtiene el descuento actual aplicable al usuario.
     * Por defecto, devuelve el descuento base (sobrescrito en subclases premium).
     *
     * Pre: El objeto Usuario debe estar inicializado.
     * Pos: Retorna el porcentaje de descuento que aplica al usuario.
     *
     * @return Descuento actual del usuario.
     */
    public double obtenerDescuentoActual() { 
        return descuentoBase; 
    }

    /**
     * Acumula una compra realizada por el usuario.
     * En la clase base no realiza ninguna acción, pero puede ser sobrescrito por subclases.
     *
     * Pre: El monto debe ser mayor o igual a cero.
     * Pos: Se actualiza la información del usuario si aplica.
     *
     * @param monto Valor total de la compra realizada.
     */
    public void acumularCompra(double monto) { }
}
