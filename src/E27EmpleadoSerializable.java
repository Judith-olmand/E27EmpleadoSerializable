import java.util.HashSet;
import java.util.Set;

public class E27EmpleadoSerializable{
    public static void main(String[] args){
        Set<Empleado> empleados = new HashSet<>();

        empleados.add(new Empleado("Juan", 135, 1399.85));
        //USO DE GEMINI
        empleados.add(new Empleado("Elena", 136, 2450.00));
        empleados.add(new Empleado("Marcos", 137, 1820.50));
        empleados.add(new Empleado("Sofía", 138, 3100.25));
        empleados.add(new Empleado("Ricardo", 139, 1250.00));
        empleados.add(new Empleado("Lucía", 140, 2100.75));
        empleados.add(new Empleado("Andrés", 141, 1580.40));
        empleados.add(new Empleado("Valeria", 142, 2890.15));
        empleados.add(new Empleado("Juan", 135, 1399.85));

        CrearFichero.crearFichero(empleados);

        Set<Empleado> empleados2 = new HashSet<>();
        empleados2 = LeerFichero.leerFichero();

        for (Empleado empleado : empleados2) {
            System.out.println("Nombre: " + empleado.getNombre() );
            System.out.println("        Id: " + empleado.getId() );
            System.out.println("                Salario: " + empleado.getSalario() + "€");
        }
    }
}