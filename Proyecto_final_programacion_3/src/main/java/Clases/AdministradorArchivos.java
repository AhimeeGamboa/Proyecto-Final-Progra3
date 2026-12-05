package Clases;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

/**
 * Proporciona métodos para crear carpetas, copiar, mover y eliminar archivos.
 *
 * @author celia y Fernando
 */

public class AdministradorArchivos {

    public static void crearCarpeta(String ruta) throws IOException {
        Files.createDirectories(Paths.get(ruta));
    }

    public static void copiar(Path origen, Path destino) throws IOException {
        Files.copy(origen, destino, StandardCopyOption.REPLACE_EXISTING);
    }

    public static void mover(Path origen, Path destino) throws IOException {
        Files.move(origen, destino, StandardCopyOption.REPLACE_EXISTING);
    }

    public static boolean borrar(Path ruta) throws IOException {
        return Files.deleteIfExists(ruta);
    }
}
