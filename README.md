- BC3- COLECCIONES, FICHEROS Y ENTRADA/SALIDA
- PERSISTENCIA Y SERIALIZACIÓN

Gestión de Empleados con Serialización y Set

Programa en Java diseñado para gestionar registros de empleados utilizando colecciones que garantizan la unicidad de los datos y persistencia en formato binario.

🚀 Funcionalidades
- Control de Duplicados: Utiliza un HashSet para almacenar los objetos Empleado, asegurando que no existan registros idénticos (basado en nombre, ID y salario).
- Persistencia de Objetos: Implementa serialización para guardar la colección completa en un archivo llamado empleado.ser.
- Recuperación Automática: Permite leer el archivo serializado y reconstruir el conjunto de empleados manteniendo su integridad.
- Formateo de Datos: Muestra por consola la información detallada de cada empleado tras la lectura del fichero.

🛠️ Estructura técnica
- El programa utiliza una arquitectura modular basada en la serialización nativa de Java:
- HashSet<Empleado>: Garantiza que, aunque se intenten añadir empleados repetidos en el código, solo se almacene una instancia única.
- Sobrescritura de equals() y hashCode(): Fundamental en la clase Empleado para que el HashSet pueda identificar correctamente los duplicados.
- ObjectOutputStream / ObjectInputStream: Flujos de alto nivel para la transformación de objetos a bytes y viceversa.
- Interfaz Serializable: Habilita la capacidad de los objetos de tipo Empleado para ser escritos en disco.
