import java.util.ArrayList;
import java.util.List;

/**
 * Clase con la información de cada pedido, con una lista de productos y la posibilidad de
 * seguir el estado del producto en su reparto.
 *
 *  @author Alejandro Torres
 * @version v1.0
 * @since 21.04.2026
 */
public class Pedido {
    private List<Producto> productos;
    /**
     * Atributo para la lista de productos del pedido
     */
    private String estado; // "pendiente", "en camino", "entregado"
    /**
     * Atributo que permite el seguimiento del pedido
     */


    /**
     * Constructor de la clase Pedido.
     * Se crea el pedido con la lista de productos vacía
     * y establece el estado inicial como "pendiente".
     */

    public Pedido() {
        productos = new ArrayList<>();
        estado = "pendiente";
    }

    /**
     * Añade un nuevo producto a la lista del pedido.
     * @param producto hace referencia al producto que se añade de la clase Producto
     * @see Producto
     */
    public void agregarProducto(Producto producto) {
        productos.add(producto);
    }

    /**
     * Calcula el coste total sumando los precios de todos los productos en el pedido.
     * @return El coste total del pedido.
     */
    public double calcularTotal() {
        double total = 0;
        for (Producto p : productos) {
            total += p.getPrecio();
        }
        return total;
    }

    /**
     * Cambia el estado actual del pedido.
     * @param nuevoEstado El nuevo estado que se desea asignar al pedido
     */
    public void cambiarEstado(String nuevoEstado) {
        estado = nuevoEstado;
    }

    /**
     * Obtiene el estado actual del pedido.
     * @return El estado del pedido.
     */
    public String getEstado() {
        return estado;
    }
}