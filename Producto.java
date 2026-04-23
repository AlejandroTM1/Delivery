/**
 * Clase con la información de cada producto que sera posible añadir
 * a los pedidos.
 * @author Alejandro Torres
 * @version v1.0
 * @since 21.04.2026
 */
public class Producto {
    private String nombre;
    /**
     * Atributo que guarda el nombre del producto
     */
    private double precio;
    /**
     * Atributo que guarda el precio del producto
     */

    /**
     * Constructor de la clase Producto.
     * @param nombre El nombre del producto.
     * @param precio El valor del producto.
     */
    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    /**
     * Obtiene el precio del producto.
     * @return El precio actual del producto.
     */
    public double getPrecio() {
        return precio;
    }

    /**
     * Obtiene el nombre del producto.
     * @return El nombre del producto.
     */
    public String getNombre() {
        return nombre;
    }
}