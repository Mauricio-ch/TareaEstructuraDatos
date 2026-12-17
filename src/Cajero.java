import java.util.HashSet;

/**
 * CLASE HIJA 3.
 * Cajero hereda de Empleado y agrega los métodos de pago que acepta.
 */
public class Cajero extends Empleado {

    // Atributo propio de Cajero.
    private int numeroCaja;

    // HashSet: conjunto que no permite elementos repetidos ni garantiza un orden.
    private HashSet<String> metodosPago;

    public Cajero(String nombre, int edad, double salario, int numeroCaja) {
        // Llama al constructor de la clase padre.
        super(nombre, edad, salario);
        this.puesto = "Cajero";
        this.numeroCaja = numeroCaja;
        this.metodosPago = new HashSet<>();
    }

    // add devuelve true si el elemento se agregó y false si ya estaba en el conjunto.
    public void agregarMetodoPago(String metodo) {
        if (metodosPago.add(metodo)) {
            System.out.println("Método de pago agregado: " + metodo);
        } else {
            System.out.println("Método de pago repetido, no se agrega: " + metodo);
        }
    }

    // POLIMORFISMO: versión de trabajar() propia de Cajero.
    @Override
    public void trabajar() {
        System.out.println(nombre + " cobra las cuentas en la caja " + numeroCaja + ".");
    }
}