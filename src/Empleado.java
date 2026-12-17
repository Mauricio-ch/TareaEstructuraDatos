import java.util.ArrayList;

/**
 * CLASE PADRE.
 * Guarda los datos y métodos que comparten todos los empleados del restaurante.
 * Las clases Chef, Mesero y Cajero heredan de ella.
 */
public class Empleado {

    // ---------- ENCAPSULAMIENTO: tres niveles de acceso ----------

    // public: se puede leer y modificar desde cualquier clase.
    public String nombre;

    // protected: lo pueden usar las clases hijas (y las clases del mismo paquete).
    protected String puesto;

    // private: solo se puede usar dentro de esta clase.
    // Desde fuera se accede con los métodos getter y setter.
    private int edad;
    private double salario;

    // ArrayList: lista ordenada que crece sola y permite elementos repetidos.
    protected ArrayList<String> turnos;

    // Constructor: se ejecuta al crear un objeto y da valor inicial a los atributos.
    public Empleado(String nombre, int edad, double salario) {
        this.nombre = nombre;
        this.puesto = "Empleado general";
        // Se usan los setters para que los datos pasen por la validación.
        setEdad(edad);
        setSalario(salario);
        this.turnos = new ArrayList<>();
    }

    // ---------- GETTERS Y SETTERS ----------

    // Getter: devuelve el valor del atributo privado edad.
    public int getEdad() {
        return edad;
    }

    // Setter: cambia la edad solo si el valor es válido.
    // Es final porque el constructor lo llama: así una clase hija no puede alterarlo.
    public final void setEdad(int edad) {
        if (edad >= 18) {
            this.edad = edad;
        } else {
            System.out.println("Edad no válida: debe ser de 18 años o más.");
        }
    }

    // Getter: devuelve el valor del atributo privado salario.
    public double getSalario() {
        return salario;
    }

    // Setter: cambia el salario solo si no es negativo.
    public final void setSalario(double salario) {
        if (salario >= 0) {
            this.salario = salario;
        } else {
            System.out.println("Salario no válido: no puede ser negativo.");
        }
    }

    // ---------- MÉTODOS QUE HEREDAN LAS CLASES HIJAS ----------

    // Agrega un turno al final del ArrayList.
    public void agregarTurno(String turno) {
        turnos.add(turno);
    }

    // Muestra los datos del empleado. Las hijas lo usan sin volver a escribirlo.
    public void mostrarDatos() {
        System.out.println(nombre + " | " + puesto + " | " + edad + " años | $"
                + salario + " | Turnos: " + turnos);
    }

    // ---------- POLIMORFISMO ----------

    // Cada clase hija vuelve a escribir este método (@Override) a su manera.
    public void trabajar() {
        System.out.println(nombre + " realiza tareas generales del restaurante.");
    }
}
