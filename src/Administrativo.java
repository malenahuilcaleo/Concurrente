import java.util.Map;

public class Administrativo extends Empleado{

    private static final Map<Integer, Double> ADICIONAL_POR_CATEGORIA = Map.of(
        1, 10000.0,  // Categoria 1: $10,000
        2, 20000.0,  // Categoria 2: $20,000
        3, 30000.0   // Categoria 3: $30,000
    );



    private boolean asistenciaPerfecta ;
    private int categoria;

    public Administrativo(String nombre, int dni, String direccion, String legajo, int antiguedad, double salarioBase, int categoria){
        super(nombre, dni, direccion, legajo, antiguedad, salarioBase);
        asistenciaPerfecta=true;
        this.categoria= categoria;
    }

    public int getCategoria() {
        return categoria;
    }

    
    public double calcularAdicional() {
        double adicionalBase = ADICIONAL_POR_CATEGORIA.getOrDefault(this.categoria, 0.0);
        return adicionalBase + (this.asistenciaPerfecta ? 5000 : 0);
    }

      public String toString() {
        return super.toString() + " - Administrativo - Categoria: " + categoria + 
               " - Asistencia Perfecta: " + (asistenciaPerfecta ? "Si" : "No");
    }

}