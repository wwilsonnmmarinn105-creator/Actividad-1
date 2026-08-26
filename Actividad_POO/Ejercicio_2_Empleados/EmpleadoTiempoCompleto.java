public class EmpleadoTiempoCompleto extends Empleado {

    private long bonificacion;

    // Constructor
    public EmpleadoTiempoCompleto(
            String nombre,
            double salario,
            long bonificacion) {

        super(nombre, salario);

        this.bonificacion = bonificacion;
    }

    // Getter
    public long getBonificacion() {

        return bonificacion;
    }

    // Setter
    public void setBonificacion(long bonificacion) {

        this.bonificacion = bonificacion;
    }

    // Sobreescritura del método
    @Override
    public double calcularSalario() {

        return salario + bonificacion;
    }
}