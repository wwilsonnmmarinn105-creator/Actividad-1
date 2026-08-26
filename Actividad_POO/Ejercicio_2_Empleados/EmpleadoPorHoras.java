public class EmpleadoPorHoras extends Empleado {

    private int horasTrabajadas;
    private double valorHora;

    // Constructor
    public EmpleadoPorHoras(
            String nombre,
            double salario,
            int horasTrabajadas,
            double valorHora) {

        super(nombre, salario);

        this.horasTrabajadas = horasTrabajadas;
        this.valorHora = valorHora;
    }

    // Getter
    public int getHorasTrabajadas() {

        return horasTrabajadas;
    }

    // Setter
    public void setHorasTrabajadas(int horasTrabajadas) {

        this.horasTrabajadas = horasTrabajadas;
    }

    // Getter
    public double getValorHora() {

        return valorHora;
    }

    // Setter
    public void setValorHora(double valorHora) {

        this.valorHora = valorHora;
    }

    // Sobreescritura
    @Override
    public double calcularSalario() {

        return horasTrabajadas * valorHora;
    }
}