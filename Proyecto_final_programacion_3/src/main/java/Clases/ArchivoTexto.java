package Clases;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Permite exportar e importar información de frutas mediante archivos de texto.
 *
 * @author celia & Fernando 
 */

public class ArchivoTexto {

    public static void exportar(File destino, List<Fruta> frutas) throws IOException {
        try (BufferedWriter escritor = new BufferedWriter(new FileWriter(destino))) {
            escritor.write("id,nombre,precio");
            escritor.newLine();
            for (Fruta fruta : frutas) {
                escritor.write(fruta.getId() + "," + fruta.getNombre() + "," + fruta.getPrecio());
                escritor.newLine();
            }
        }
    }

    public static List<String> importar(File origen) throws IOException {
        List<String> lineas = new ArrayList<>();
        try (BufferedReader lector = new BufferedReader(new FileReader(origen))) {
            lector.readLine();
            String linea;
            while ((linea = lector.readLine()) != null) {
                if (!linea.trim().isEmpty()) {
                    lineas.add(linea);
                }
            }
        }
        return lineas;
    }
}
