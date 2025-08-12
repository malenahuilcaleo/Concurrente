import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

public class Empresa {

    private String nombre;
    private List<Empleado> empleados;
    private Map<String, Double> adicionalesPorTitulo; 

    // Constructor
    public Empresa(String nombre) {
        this.nombre = nombre;
        this.empleados = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    // Agregar empleados
    public void agregarEmpleado(Empleado empleado) {
        empleados.add(empleado);
    }

    public void listarEmpleados(){
        for (int i = 0; i < empleados.size(); i++) {
            Empleado emp = empleados.get(i);
            System.out.println("Empleado " + i + ": " + emp.getNombre());
        }
    }

    public List<Empleado> empleadosConAntiguedadMayorA(int años) {

    List<Empleado> empleadosFiltrados = new ArrayList<>();

    // Recorro la lista original de empleados
    for (Empleado emp : empleados) {
        
        if (emp.getAntiguedad() > años) {
            //  Si cumple, agregarlo a la lista resultado
            empleadosFiltrados.add(emp);
        }
    }
    return empleadosFiltrados;
    }

    public List<Empleado> empleadosConTitulo(String titulo) {
        List<Empleado> filtrados = new ArrayList<>();
        for (Empleado emp : empleados) {
            if (emp instanceof Desarrollador && ((Desarrollador) emp).getTitulo().equals(titulo)) {
                filtrados.add(emp);
            }
        }
        filtrados.sort(Comparator.comparing(Empleado::getLegajo)); // Ordena por legajo
    return filtrados;
}


}