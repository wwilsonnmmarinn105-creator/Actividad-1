public abstract class Empleado {

    protected String nombre;
    protected double salario;

    // Constructor
    public Empleado(String nombre, double salario) {

        this.nombre = nombre;
        this.salario = salario;
    }

    // Getter nombre
    public String getNombre() {

        return nombre;
    }

    // Setter nombre
    public void setNombre(String nombre) {

        this.nombre = nombre;
    }

    // Getter salario
    public double getSalario() {

        return salario;
    }

    // Setter salario
    public void setSalario(double salario) {

        this.salario = salario;
    }

    // Método abstracto
    public abstract double calcularSalario();
}