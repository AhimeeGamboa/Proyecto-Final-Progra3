package Clases;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.List;

/**
 * Administra el almacenamiento de frutas mediante archivos
 * de acceso aleatorio, permitiendo realizar operaciones CRUD,
 * consultas y respaldos de información.
 */

public class ArchivoFrutas {

    private static final int TAM_NOMBRE = 30;
    private static final int TAM_REGISTRO = 4 + (TAM_NOMBRE * 2) + 8 + 1;
    private final File archivo;

    public ArchivoFrutas(String ruta) {
        this.archivo = new File(ruta);
        File carpeta = archivo.getParentFile();
        if (carpeta != null) {
            carpeta.mkdirs();
        }
    }

    public synchronized void alta(Fruta fruta) throws IOException {
        try (RandomAccessFile raf = new RandomAccessFile(archivo, "rw")) {
            raf.seek(raf.length());
            escribir(raf, fruta);
        }
    }

    public synchronized Fruta altaAutomatica(String nombre, double precio) throws IOException {
        Fruta fruta = new Fruta(siguienteId(), nombre, precio);
        alta(fruta);
        return fruta;
    }

    public synchronized Fruta consultar(int posicion) throws IOException {
        if (!archivo.exists()) {
            return null;
        }
        try (RandomAccessFile raf = new RandomAccessFile(archivo, "r")) {
            long inicio = (long) posicion * TAM_REGISTRO;
            if (posicion < 0 || inicio >= raf.length()) {
                return null;
            }
            raf.seek(inicio);
            return leer(raf);
        }
    }

    public synchronized void modificar(int posicion, Fruta fruta) throws IOException {
        try (RandomAccessFile raf = new RandomAccessFile(archivo, "rw")) {
            long inicio = (long) posicion * TAM_REGISTRO;
            if (posicion < 0 || inicio >= raf.length()) {
                throw new IOException("El registro no existe.");
            }
            raf.seek(inicio);
            escribir(raf, fruta);
        }
    }

    public synchronized void baja(int posicion) throws IOException {
        try (RandomAccessFile raf = new RandomAccessFile(archivo, "rw")) {
            long inicio = (long) posicion * TAM_REGISTRO;
            if (posicion < 0 || inicio >= raf.length()) {
                throw new IOException("El registro no existe.");
            }
            raf.seek(inicio + 4 + (TAM_NOMBRE * 2) + 8);
            raf.writeBoolean(false);
        }
    }

    public synchronized List<Fruta> listar() throws IOException {
        List<Fruta> lista = new ArrayList<>();
        if (!archivo.exists()) {
            return lista;
        }
        try (RandomAccessFile raf = new RandomAccessFile(archivo, "r")) {
            while (raf.getFilePointer() < raf.length()) {
                Fruta fruta = leer(raf);
                if (fruta.isActivo()) {
                    lista.add(fruta);
                }
            }
        }
        return lista;
    }

    public synchronized int buscarPosicionPorId(int id) throws IOException {
        if (!archivo.exists()) {
            return -1;
        }
        try (RandomAccessFile raf = new RandomAccessFile(archivo, "r")) {
            int posicion = 0;
            while (raf.getFilePointer() < raf.length()) {
                Fruta fruta = leer(raf);
                if (fruta.isActivo() && fruta.getId() == id) {
                    return posicion;
                }
                posicion++;
            }
        }
        return -1;
    }

    public synchronized int siguienteId() throws IOException {
        int maximo = 0;
        if (!archivo.exists()) {
            return 1;
        }
        try (RandomAccessFile raf = new RandomAccessFile(archivo, "r")) {
            while (raf.getFilePointer() < raf.length()) {
                maximo = Math.max(maximo, leer(raf).getId());
            }
        }
        return maximo + 1;
    }

    public synchronized void respaldar(File destino) throws IOException {
        if (!archivo.exists()) {
            throw new IOException("Todavía no hay datos para respaldar.");
        }
        copiarBytes(archivo, destino);
    }

    public synchronized void restaurar(File origen) throws IOException {
        if (!origen.exists()) {
            throw new IOException("El archivo de respaldo no existe.");
        }
        if (origen.length() % TAM_REGISTRO != 0) {
            throw new IOException("El archivo no tiene el formato de frutas.");
        }
        copiarBytes(origen, archivo);
    }

    private void copiarBytes(File origen, File destino) throws IOException {
        try (FileInputStream entrada = new FileInputStream(origen);
             FileOutputStream salida = new FileOutputStream(destino)) {
            byte[] buffer = new byte[4096];
            int leidos;
            while ((leidos = entrada.read(buffer)) != -1) {
                salida.write(buffer, 0, leidos);
            }
        }
    }

    private void escribir(RandomAccessFile raf, Fruta fruta) throws IOException {
        raf.writeInt(fruta.getId());
        StringBuilder nombre = new StringBuilder(fruta.getNombre());
        nombre.setLength(TAM_NOMBRE);
        raf.writeChars(nombre.toString());
        raf.writeDouble(fruta.getPrecio());
        raf.writeBoolean(fruta.isActivo());
    }

    private Fruta leer(RandomAccessFile raf) throws IOException {
        int id = raf.readInt();
        char[] letras = new char[TAM_NOMBRE];
        for (int i = 0; i < TAM_NOMBRE; i++) {
            letras[i] = raf.readChar();
        }
        String nombre = new String(letras).replace('\0', ' ').trim();
        double precio = raf.readDouble();
        boolean activo = raf.readBoolean();
        return new Fruta(id, nombre, precio, activo);
    }
}
