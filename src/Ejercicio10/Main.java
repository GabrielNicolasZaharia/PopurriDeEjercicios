package Ejercicio10;

import java.io.*;

public class Main {

    public static void copiarArchivo(String rutaOrigen, String rutaDestino, boolean reemplazar)
            throws IOException {

        File origen = new File(rutaOrigen);
        File destino = new File(rutaDestino);
        if (!origen.isFile()) {
            throw new FileNotFoundException("El archivo de origen no existe: " + rutaOrigen);
        }

        if (destino.isDirectory()) {
            destino = new File(destino, origen.getName());
        }
        if (origen.getCanonicalFile().equals(destino.getCanonicalFile())) {
            throw new IOException("El origen y el destino son el mismo archivo");
        }
        if (destino.exists() && !reemplazar) {
            throw new IOException("El archivo de destino ya existe: " + destino.getPath());
        }
        try (InputStream in = new BufferedInputStream(new FileInputStream(origen));
             OutputStream out = new BufferedOutputStream(new FileOutputStream(destino))) {

            byte[] buffer = new byte[4096];
            int leidos;
            while ((leidos = in.read(buffer)) != -1) {
                out.write(buffer, 0, leidos);
            }
        }
    }

    public static void main(String[] args) {
        try { //tener directorio de "copias", y meter dentro un file que se llame otro, fuera de copias en la misma carpeta de ejercicio10 poner un txt de "datos"
            copiarArchivo("/home/estudiante/Escritorio/Clases/Entornos/PopurriDeEjercicios/src/Ejercicio10/datos", "/home/estudiante/Escritorio/Clases/Entornos/PopurriDeEjercicios/src/Ejercicio10/copias", false);
            copiarArchivo("/home/estudiante/Escritorio/Clases/Entornos/PopurriDeEjercicios/src/Ejercicio10/datos", "/home/estudiante/Escritorio/Clases/Entornos/PopurriDeEjercicios/src/Ejercicio10/copias/otro", true);
            System.out.println("Copia realizada correctamente");
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}