import java.util.LinkedList;

/**
 * CLASE HIJA 2.
 * Mesero hereda de Empleado y agrega el manejo de pedidos.
 */
public class Mesero extends Empleado {

    // Atributo propio de Mesero.
    private int mesasAsignadas;

    // LinkedList: lista enlazada. Aquí se usa como fila (cola):
    // el primer pedido que entra es el primero que se entrega.
    private LinkedList<String> pedidos;

    public Mesero(String nombre, int edad, double salario, int mesasAsignadas) {
        // Llama al constructor de la clase padre.
        super(nombre, edad, salario);
        this.puesto = "Mesero";
        this.mesasAsignadas = mesasAsignadas;
        this.pedidos = new LinkedList<>();
    }

    // Agrega el pedido al final de la fila.
    public void tomarPedido(String pedido) {
        pedidos.addLast(pedido);
    }

    // Saca y entrega el primer pedido de la fila, si hay alguno.
    public void entregarPedido() {
        if (pedidos.isEmpty()) {
            System.out.println(nombre + " no tiene pedidos pendientes.");
        } else {
            System.out.println(nombre + " entrega: " + pedidos.removeFirst()
                    + " | Pendientes: " + pedidos);
        }
    }

    // POLIMORFISMO: versión de trabajar() propia de Mesero.
    @Override
    public void trabajar() {
        System.out.println(nombre + " atiende " + mesasAsignadas + " mesas.");
    }
}
