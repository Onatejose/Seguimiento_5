package model;

public class Reserva {

    private Usuario usuario;
    private Pasaje pasaje;
    private double precioBruto;
    private double totalPagar;

    /**
     * Crea una nueva reserva entre un usuario y un pasaje.
     * Calcula automáticamente el precio bruto y el total a pagar
     * considerando el descuento del usuario.
     *
     * Pre: El usuario y el pasaje deben ser válidos y no nulos.
     * Pos: Se inicializa un objeto Reserva con los valores calculados de precio bruto y total a pagar.
     *
     * @param usuario Usuario que realiza la reserva.
     * @param pasaje Pasaje asociado a la reserva.
     */
    public Reserva(Usuario usuario, Pasaje pasaje) {
        this.usuario = usuario;
        this.pasaje = pasaje;
        this.precioBruto = calcularPrecioBruto(pasaje);
        this.totalPagar = calcularTotal(usuario, pasaje);
    }

    /**
     * Calcula el precio bruto de un pasaje según su clase y distancia.
     * Los vuelos ejecutivos tienen un multiplicador mayor que los económicos.
     *
     * Pre: El pasaje debe estar correctamente inicializado con sus datos de clase y kilómetros.
     * Pos: Devuelve el precio bruto calculado sin aplicar descuentos.
     *
     * @param p Pasaje del cual se desea calcular el precio bruto.
     * @return Valor bruto del pasaje antes de aplicar descuentos.
     */
    private double calcularPrecioBruto(Pasaje p) {
        double tarifa = 0.20;
        double mult;
        if (p.getClase() == ClaseVuelo.ECONOMICA) {
            mult = 1.0;
        } else {
            mult = 2.5;
        }
        return p.getKilometros() * tarifa * mult;
    }

    /**
     * Calcula el total a pagar aplicando el descuento del usuario al precio bruto.
     * Si el descuento supera el precio, el total se ajusta a cero.
     *
     * Pre: El usuario y el pasaje deben estar correctamente inicializados.
     * Pos: Retorna el valor total a pagar luego de aplicar el descuento correspondiente.
     *
     * @param u Usuario que realiza la reserva.
     * @param p Pasaje seleccionado por el usuario.
     * @return Total a pagar después de aplicar el descuento.
     */
    private double calcularTotal(Usuario u, Pasaje p) {
        double bruto = calcularPrecioBruto(p);
        double descuento = (u.obtenerDescuentoActual() / 100.0) * bruto;
        double total = bruto - descuento;
        if (total < 0) {
            total = 0;
        }
        return total;
    }

    /**
     * Obtiene el valor total a pagar de la reserva.
     *
     * Pre: La reserva debe haber sido creada correctamente.
     * Pos: Devuelve el monto total calculado.
     *
     * @return Total a pagar por la reserva.
     */
    public double getTotalPagar() { 
        return totalPagar; 
    }

    /**
     * Genera un resumen detallado de la reserva.
     * Incluye información del cliente, vuelo, clase, distancia,
     * precio bruto y total a pagar.
     *
     * Pre: La reserva debe estar completamente inicializada con usuario y pasaje válidos.
     * Pos: Devuelve una cadena formateada con todos los datos relevantes de la reserva.
     *
     * @return Texto con el resumen completo de la reserva.
     */
    public String resumen() {
        String tipoTexto;
        if (usuario.esPremium()) {
            tipoTexto = "Premium (" + usuario.obtenerDescuentoActual() + "%)";
        } else {
            tipoTexto = "Regular";
        }
        String r = "Resumen de Reserva\n" +
                "Cliente: " + usuario.getNombreCompleto() + " (Doc: " + usuario.getDocumento() + ")\n" +
                "Tipo: " + tipoTexto + "\n" +
                "Vuelo: " + pasaje.getAerolinea() + " " + pasaje.getNumeroVuelo() + "\n" +
                "Ruta: " + pasaje.getCiudadSalida() + " → " + pasaje.getCiudadLlegada() + "\n" +
                "Fecha salida: " + pasaje.getFechaSalida() + "\n" +
                "Clase: " + pasaje.getClase() + " (" + pasaje.detalleClase() + ")\n" +
                "Distancia: " + pasaje.getKilometros() + " km\n" +
                "Precio bruto: $" + precioBruto + "\n" +
                "Total a pagar: $" + totalPagar + "\n";
        return r;
    }
}
