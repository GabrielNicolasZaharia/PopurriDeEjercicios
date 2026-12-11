//Escribe un programa que muestre los nombres de los archivos y
// los directorios que se encuentren en un directorio que se pase como argumento (args[0]).

package ejercicio9Gabriel;

import java.io.File;

public class Main {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Por favor, introduce la ruta del directorio como argumento.");
            return;
        }

        File directorio = new File(args[0]);

        if (directorio.exists() && directorio.isDirectory()) {

            String[] contenido = directorio.list();

            if (contenido != null && contenido.length > 0) {
                System.out.println("Contenido del directorio '" + args[0] + "':");
                for (String nombre : contenido) {
                    System.out.println("- " + nombre);
                }
            } else {
                System.out.println("El directorio está vacío.");
            }
        } else {
            System.out.println("La ruta proporcionada no existe o no es un directorio válido.");
        }
    }
}
