import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.List;
import java.util.Set;

public class CrearFichero {
    public static void crearFichero(Set<Empleado> empleados){

        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("empleado.ser"))) {
            oos.writeObject(empleados);
            System.out.println("Objeto Persona serializado y guardado en persona.ser");

        } catch (IOException e) {
            System.out.println("Error al guardar el objeto: " +
                    e.getMessage());
        }
    }
}
