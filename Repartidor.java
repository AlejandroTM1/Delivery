/**
 * Clase con la información del repartidor de los pedidos y su disponibilidad.
 * Permite actualizar el estado de los pedidos.
 *
 * @author Alejandro Torres
 * @version v1.0
 * @since 21.04.2026
 */
public class Repartidor {
    private String nombre;
    /**
     * Atributo que guarda el nombre del repartidor
     */
    private boolean disponible;
    /**
     * Atributo que guarda la disponibilidad del repartidor.
     */



    /**
     * Constructor de la clase Repartidor.
     * @param nombre El nombre del repartidor.
     * La disponibilidad se incializa como true, por lo que un nuevo
     * repartidor siempre se encontrará disponible
     */
    public Repartidor(String nombre) {
        this.nombre = nombre;
        this.disponible = true;
    }

    /**
     * Asigna un pedido al repartidor. Se comprueba si esta disponible para hacer el envío.
     * @param pedido El pedido a repartir.
     * @see Pedido
     */
    public void asignarPedido(Pedido pedido) {
        if (disponible) {
            disponible = false;
            pedido.cambiarEstado("en camino");
        } else {
            System.out.println("Repartidor no disponible");
        }
    }

    /**
     * Cambia el estado del pedido a entregado y ese repartidor
     * vuelve a estar disponible
     * @param pedido El pedido que se ha entregado.
     * @see Pedido
     */
    public void entregarPedido(Pedido pedido) {
        pedido.cambiarEstado("entregado");
        disponible = true;
    }
}