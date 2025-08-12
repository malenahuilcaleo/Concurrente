import java.util.Map;

public class Desarrollador extends Empleado {

     private static final Map<String, Double> ADICIONAL_POR_ROL = Map.of(
        "rol1", 10000.0,  // Categoría 1: $10,000
        "rol2", 20000.0,  // Categoría 2: $20,000
        "rol3", 30000.0   // Categoría 3: $30,000
    );

    private String rol;
    private String titulo;

    public Desarrollador(String nombre, int dni, String direccion, String legajo, int antiguedad, double salarioBase, int categoria, String rol, String unTitulo){
        super(nombre, dni, direccion, legajo, antiguedad, salarioBase);
        this.rol=rol;
        this.titulo= unTitulo;
    }
    
    public String getRol() {
        return rol;
    }
    public String getTitulo() {
        return titulo;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    public double calcularAdicional() {
        double adicionalBase = ADICIONAL_POR_ROL.getOrDefault(this.rol, 0.0);
        return adicionalBase ;
    }

     public String toString() {
        return super.toString() + " - Desarrollador - Rol: "+ rol;
    }
}