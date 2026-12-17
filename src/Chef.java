import java.util.HashMap;

/**
 * CLASE HIJA 1.
 * "extends Empleado" indica que Chef hereda los atributos y métodos de Empleado.
 */
public class Chef extends Empleado {

    // Atributo propio de Chef: no existe en la clase padre.
    private String especialidad;

    // HashMap: guarda pares clave-valor. Clave: ingrediente. Valor: cantidad.
    private HashMap<String, Integer> ingredientes;

    public Chef(String nombre, int edad, double salario, String especialidad) {
        // super(...) llama al constructor de la clase padre.
        super(nombre, edad, salario);
        // puesto se puede usar directamente porque es protected en Empleado.
        this.puesto = "Chef";
        this.especialidad = especialidad;
        this.ingredientes = new HashMap<>();
    }

    // Guarda un ingrediente. Si ya existía, put reemplaza su cantidad.
    public void agregarIngrediente(String ingrediente, int cantidad) {
        ingredientes.put(ingrediente, cantidad);
    }

    // Recorre las claves del HashMap y busca el valor de cada una.
    public void mostrarIngredientes() {
        System.out.println("Ingredientes de " + nombre + ":");
        for (String ingrediente : ingredientes.keySet()) {
            System.out.println("  - " + ingrediente + ": " + ingredientes.get(ingrediente));
        }
    }

    // POLIMORFISMO: versión de trabajar() propia de Chef.
    @Override
    public void trabajar() {
        System.out.println(nombre + " cocina platillos de " + especialidad + ".");
    }
}
