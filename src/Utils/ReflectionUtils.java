package Utils;

import java.io.File;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class ReflectionUtils {

    public static <T> List<T> getInstancesFromPackage(String packageName, Class<T> type) {
        List<T> instances = new ArrayList<>();
        ClassLoader classLoader = Thread.currentThread().getContextClassLoader();
        String path = packageName.replace('.', '/'); // Esto sirve sólo si hay paquetes anidados
        URL resource = classLoader.getResource(path);
        File directory = null;
        try {
            try {
                directory = new File(resource.toURI());
            } catch (java.net.URISyntaxException e) {
                directory = new File(resource.getPath()); // en .jar usará esta
            }

            if (directory.exists()) {
                String[] files = directory.list();
                if (files != null) {
                    for (String file : files) {
                        if (file.endsWith(".class")) {
                            String className = packageName + "." + file.substring(0, file.length() - 6);
                            try {
                                Class<?> clazz = Class.forName(className); // settear la clase
                                if (type.isAssignableFrom(clazz) && !clazz.isInterface()
                                        && !java.lang.reflect.Modifier.isAbstract(clazz.getModifiers())) {
                                    // Comprueba que sea una subclase correcta y que no sea interfaz o abstracta
                                    instances.add(type.cast(clazz.getDeclaredConstructor().newInstance()));
                                }
                            } catch (ClassNotFoundException e) {
                                System.err.println("Clase no encontrada: " + className);
                            } catch (NoSuchMethodException e) {
                                System.err.println("La clase " + className
                                        + " necesita un constructor vacío para ser cargada dinámicamente.");
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                    }
                } else {
                    System.out.println("No tiene TeamMembers");
                }
            }
        } catch (Exception e) {
            // Si falla, es porque es un .jar, asique hace esto:
            // *HACER** */
        }
        return instances;
    }
}
