import java.util.ArrayList;

/**
 * CLASE PRINCIPAL.
 * Contiene el método main, que es donde empieza a ejecutarse el programa.
 */
public class Main {

    public static void main(String[] args) {
        // Cada método muestra uno de los temas de la tarea.
        demostrarHerencia();
        demostrarPolimorfismo();
        demostrarEncapsulamiento();
        demostrarTiposDeDatos();
    }

    // 1. HERENCIA: los objetos hijos usan métodos del padre y también los suyos.
    private static void demostrarHerencia() {
        System.out.println("===== 1. HERENCIA Y COLECCIONES =====");

        // Se crea un objeto de cada clase hija.
        Chef chef = new Chef("Laura", 35, 18000.0, "cocina mexicana");
        Mesero mesero = new Mesero("Carlos", 24, 9500.0, 5);
        Cajero cajero = new Cajero("Sofía", 29, 10500.0, 2);

        // agregarTurno y mostrarDatos están escritos solo en Empleado,
        // pero las hijas los pueden usar porque los heredan.
        chef.agregarTurno("Matutino");
        chef.agregarTurno("Vespertino");
        mesero.agregarTurno("Vespertino");
        cajero.agregarTurno("Matutino");
        chef.mostrarDatos();
        mesero.mostrarDatos();
        cajero.mostrarDatos();

        // Métodos propios de Chef (HashMap).
        chef.agregarIngrediente("Tomate", 20);
        chef.agregarIngrediente("Cebolla", 12);
        chef.mostrarIngredientes();

        // Métodos propios de Mesero (LinkedList).
        mesero.tomarPedido("Tacos");
        mesero.tomarPedido("Sopa");
        mesero.entregarPedido();

        // Métodos propios de Cajero (HashSet). "Efectivo" se repite a propósito.
        cajero.agregarMetodoPago("Efectivo");
        cajero.agregarMetodoPago("Tarjeta");
        cajero.agregarMetodoPago("Efectivo");
    }

    // 2. POLIMORFISMO: un mismo método se comporta distinto según el objeto.
    private static void demostrarPolimorfismo() {
        System.out.println("\n===== 2. POLIMORFISMO =====");

        // La variable es de tipo Empleado (padre), pero usa el constructor de una hija.
        Empleado empleado1 = new Chef("Miguel", 41, 20000.0, "mariscos");
        Empleado empleado2 = new Mesero("Ana", 22, 9000.0, 4);
        Empleado empleado3 = new Cajero("Jorge", 33, 10800.0, 1);
        // Este objeto sí es de la clase padre, para comparar el resultado.
        Empleado empleado4 = new Empleado("Elena", 27, 8500.0);

        // Como todos son Empleado, se pueden guardar en la misma lista.
        ArrayList<Empleado> empleados = new ArrayList<>();
        empleados.add(empleado1);
        empleados.add(empleado2);
        empleados.add(empleado3);
        empleados.add(empleado4);

        // El ciclo llama al mismo método en todos los objetos.
        // Java ejecuta la versión que corresponde a la clase real de cada uno.
        for (int i = 0; i < empleados.size(); i++) {
            empleados.get(i).trabajar();
        }
    }

    // 3. ENCAPSULAMIENTO: los datos privados se leen y cambian con getters y setters.
    private static void demostrarEncapsulamiento() {
        System.out.println("\n===== 3. ENCAPSULAMIENTO =====");

        Empleado empleado = new Empleado("Raúl", 30, 8000.0);

        // nombre es público: se modifica directamente.
        empleado.nombre = "Raúl Pérez";

        // salario es privado: escribir empleado.salario = 9000 daría error al compilar.
        System.out.println("Salario inicial de " + empleado.nombre + ": $" + empleado.getSalario());
        empleado.setSalario(9000.0);
        System.out.println("Salario nuevo: $" + empleado.getSalario());

        // El setter rechaza un valor incorrecto y conserva el anterior.
        empleado.setSalario(-500.0);
        System.out.println("Salario después del intento: $" + empleado.getSalario());
    }

    // 4. TIPOS DE DATOS: cada variable primitiva va seguida de su versión objeto.
    // Un primitivo guarda solo el valor. Un objeto (clase envolvente) además
    // tiene métodos y puede valer null.
    private static void demostrarTiposDeDatos() {
        System.out.println("\n===== 4. TIPOS PRIMITIVOS Y NO PRIMITIVOS =====");

        // 1) Número entero
        int edad_primitiva = 25;
        Integer edad_objeto = 25;

        // 2) Número decimal de doble precisión
        double salario_primitivo = 9500.50;
        Double salario_objeto = 9500.50;

        // 3) Número decimal de precisión simple (lleva una f al final)
        float calificacion_primitiva = 4.8f;
        Float calificacion_objeto = 4.8f;

        // 4) Número entero grande (lleva una L al final)
        long telefono_primitivo = 5512345678L;
        Long telefono_objeto = 5512345678L;

        // 5) Número entero corto, de -32,768 a 32,767
        short anio_primitivo = 2026;
        Short anio_objeto = 2026;

        // 6) Número entero muy pequeño, de -128 a 127
        byte mesas_primitivo = 5;
        Byte mesas_objeto = 5;

        // 7) Un solo carácter, entre comillas simples
        char turno_primitivo = 'M';
        Character turno_objeto = 'M';

        // 8) Verdadero o falso
        boolean activo_primitivo = true;
        Boolean activo_objeto = true;

        // Se imprime cada par para comprobar que guardan el mismo valor.
        System.out.println("int / Integer:       " + edad_primitiva + " / " + edad_objeto);
        System.out.println("double / Double:     " + salario_primitivo + " / " + salario_objeto);
        System.out.println("float / Float:       " + calificacion_primitiva + " / " + calificacion_objeto);
        System.out.println("long / Long:         " + telefono_primitivo + " / " + telefono_objeto);
        System.out.println("short / Short:       " + anio_primitivo + " / " + anio_objeto);
        System.out.println("byte / Byte:         " + mesas_primitivo + " / " + mesas_objeto);
        System.out.println("char / Character:    " + turno_primitivo + " / " + turno_objeto);
        System.out.println("boolean / Boolean:   " + activo_primitivo + " / " + activo_objeto);

        // Diferencia 1: el objeto tiene métodos; el primitivo no.
        System.out.println("edad_objeto convertida a texto: " + edad_objeto.toString());

        // Diferencia 2: el objeto puede quedarse sin valor (null); el primitivo no.
        edad_objeto = null;
        System.out.println("edad_objeto sin valor: " + edad_objeto);
    }
}
