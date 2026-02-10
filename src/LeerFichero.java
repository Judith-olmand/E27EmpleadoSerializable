import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class LeerFichero {
    public static Set<Empleado> leerFichero(){
        Set<Empleado> empleados = new HashSet<>();

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("empleado.ser"))) {
            empleados = (Set<Empleado>) ois.readObject();



        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error al leer el objeto: " + e.getMessage());
        }

        return empleados;
    }
}
