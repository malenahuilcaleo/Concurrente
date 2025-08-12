import java.time.LocalDate;
import java.time.Period;

abstract class Empleado extends Persona {
    protected String legajo;
    protected LocalDate fechaIngreso;
    protected int horasTrabajadas;
    protected double salarioBase;


    protected Empleado(String nombre, int dni, String direccion, String legajo, int antiguedad, double salarioBase) {
        super(dni, nombre, direccion);  // Llama al constructor de Persona
        this.legajo = legajo;
        this.salarioBase = salarioBase;
        this.fechaIngreso= LocalDate.now();
    }

    public int getAntiguedad() {
        return Period.between(fechaIngreso, LocalDate.now()).getYears();
    }
    public String getLegajo() {
        return legajo;
    }

    public abstract double calcularAdicional();

    public double calcularSalario() {
        double plus = calcularAdicional();
        double horasExtras = horasTrabajadas > 160 ? 
                           (horasTrabajadas - 160) * (salarioBase * 0.05) : 0;
        return salarioBase * (1 + getAntiguedad() * 0.02) + plus + horasExtras;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(
            "\n- Legajo: %s\n- Antigüedad: %d años\n- Salario: $%.2f",
            legajo, getAntiguedad(), calcularSalario());
    }
}