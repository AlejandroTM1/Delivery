/**
 * Clase con los datos principales de los clientes que permite la creación de un pedido.
 * @author Alejandro Torres
 * @version v1.0
 * @since 21.04.2026
 */
public class Cliente {
    private String nombre;
    /**
     * Atributo nombre para el nombre del Cliente
    * */
    private String direccion;
    /**
     * Atributo dirección para la dirección del Cliente
     * */

    /**
     * Constructor de la clase Cliente.
     * @param nombre    El nombre completo del cliente.
     * @param direccion La dirección del cliente.
     */
    public Cliente(String nombre, String direccion) {
        this.nombre = nombre;
        this.direccion = direccion;
    }

    /**
     * Crea y devuelve un nuevo pedido asociado al cliente
     * @return Un nuevo objeto de la clase Pedido.
     * @see Pedido
     */
    public Pedido crearPedido() {
        return new Pedido();
    }

    /**
     * Obtiene el nombre del cliente.
     * * @return El nombre del cliente.
     */
    public String getNombre() {
        return nombre;
    }
}