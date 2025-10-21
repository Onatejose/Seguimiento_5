package model;
import java.time.LocalDate;

public class UsuarioPremium extends Usuario implements Descuentable {

    private double totalComprado; 

    /**
     * Constructor para crear un usuario premium.
     * Inicializa los atributos heredados y asigna los valores específicos
     * de un usuario premium, incluyendo la fecha de inscripción y el descuento base.
     *
     * Pre: Los parámetros deben ser válidos y no nulos.
     * Pos: Se crea un usuario premium con total de compras en cero.
     *
     * @param nombreCompleto Nombre completo del usuario.
     * @param documento Documento de identidad del usuario.
     * @param email Correo electrónico del usuario.
     * @param telefono Teléfono del usuario.
     * @param fechaInscripcion Fecha de inscripción como usuario premium.
     * @param descuentoBase Descuento base inicial asignado al usuario.
     */
    public UsuarioPremium(String nombreCompleto, String documento, String email, String telefono, LocalDate fechaInscripcion, double descuentoBase) {
        super(nombreCompleto, documento, email, telefono);
        this.fechaInscripcion = fechaInscripcion;
        this.premium = true;
        this.descuentoBase = descuentoBase;
        this.totalComprado = 0;
    }

    /**
     * Acumula el monto de una nueva compra al total del usuario premium.
     *
     * Pre: El monto debe ser mayor que cero.
     * Pos: El monto se suma al total de compras acumuladas por el usuario.
     *
     * @param monto Valor total de la compra realizada.
     */
    @Override
    public void acumularCompra(double monto) {
        if (monto > 0) {
            totalComprado = totalComprado + monto;
        }
    }

    /**
     * Obtiene el total de compras acumuladas por el usuario premium.
     *
     * Pre: El objeto UsuarioPremium debe estar inicializado.
     * Pos: Devuelve el valor total acumulado de las compras realizadas.
     *
     * @return Total de dinero acumulado en compras.
     */
    public double getTotalComprado() { 
        return totalComprado; 
    }

    /**
     * Calcula el descuento actual del usuario premium.
     * Por cada millón acumulado en compras, se agrega un 1% adicional al descuento base.
     *
     * Pre: El total de compras debe ser mayor o igual a cero.
     * Pos: Retorna el porcentaje de descuento actualizado según las compras acumuladas.
     *
     * @return Descuento total calculado para el usuario premium.
     */
    public double calcularDescuento() {
        double millones = Math.floor(totalComprado / 1000000.0);
        double adicional = millones * 1.0;
        double total = getDescuentoBase() + adicional;
        return total;
    }

    /**
     * Retorna el descuento actual del usuario premium.
     * Este valor se calcula dinámicamente en función del total de compras realizadas.
     *
     * Pre: El objeto UsuarioPremium debe estar inicializado.
     * Pos: Devuelve el porcentaje total de descuento aplicable.
     *
     * @return Descuento actual aplicado al usuario premium.
     */
    @Override
    public double obtenerDescuentoActual() {
        return calcularDescuento();
    }
}
