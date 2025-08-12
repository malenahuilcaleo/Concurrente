import java.time.LocalDate;

public class Persona {
    protected String nombre;
    protected int dni;
    protected String direccion;
    protected LocalDate fechaNacimiento;
    protected String sexo;
    
    public Persona(int numDni){
        this.dni= numDni;
    }

    public Persona(int numDni, String unNombre, String unaDireccion, LocalDate unaFecha, String unSexo ){
        this.dni= numDni;
        this.nombre= unNombre;
        this.direccion= unaDireccion;
        this.fechaNacimiento= unaFecha;
        this.sexo= unSexo;
    }

    public Persona(int numDni, String unNombre, String unaDireccion ){
        this.dni= numDni;
        this.nombre= unNombre;
        this.direccion= unaDireccion;
    }



    @Override
    public String toString() {
        return String.format("%s (DNI: %s)", nombre, dni);
    }

    public String getDireccion() {
        return direccion;
    }
    public int getDni() {
        return dni;
    }
    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }
    public String getNombre() {
        return nombre;
    }
    public String getSexo() {
        return sexo;
    }
    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }
    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void setSexo(String sexo) {
        this.sexo = sexo;
    }
    
}
