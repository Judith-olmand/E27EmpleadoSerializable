import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class LeerFichero {
    public static void leerFichero(){

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("empleado.ser"))) {
            Set<Empleado> empleados = (Set<Empleado>) ois.readObject();

            for (Empleado empleado : empleados) {
                System.out.println("Nombre: " + empleado.getNombre() );
                System.out.println("        Id: " + empleado.getId() );
                System.out.println("                Salario: " + empleado.getSalario() + "€");
            }

        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error al leer el objeto: " + e.getMessage());
        }

    }
}
