/**
 * Clase para la ejecución del programa
 *
 *@author Alejandro Torres
 *@version v1.0
 * @since 21.04.2026
 *
 * */
public class Main {

    /**
     * Método que se utiliza para ejecutar el programa principal
     * */
    public static void main(String[] args) {
        Cliente cliente = new Cliente("Antonio Helguera", "Calle Génova 12");
        Repartidor repartidor = new Repartidor("Luis");

        Producto p1 = new Producto("Pizza carbonara", 10.0);
        Producto p2 = new Producto("Refresco", 2.5);

        Pedido pedido = cliente.crearPedido();
        pedido.agregarProducto(p1);
        pedido.agregarProducto(p2);

        System.out.println("Total: " + pedido.calcularTotal());

        repartidor.asignarPedido(pedido);
        System.out.println("Estado: " + pedido.getEstado());

        repartidor.entregarPedido(pedido);
        System.out.println("Estado final: " + pedido.getEstado());
    }
}