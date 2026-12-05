package Clases;

import java.util.regex.Pattern;

/**
 * Contiene patrones y métodos para validar nombres, precios y carpetas.
 *
 * @author celia & Fernando
 */

public class Validador {

    public static final Pattern NOMBRE = Pattern.compile("^\\p{L}+(?:[ '\\-]\\p{L}+)*$");
    public static final Pattern PRECIO = Pattern.compile("^\\d{1,4}(?:\\.\\d{1,2})?$");
    public static final Pattern CARPETA = Pattern.compile("^[\\w\\- ]{1,40}$");

    public static String normalizar(String texto) {
        return texto.trim().replaceAll("\\s+", " ");
    }

    public static String validarFruta(String nombre, String precio) {
        String limpio = normalizar(nombre);
        String precioLimpio = precio.trim();
        if (limpio.isEmpty()) {
            return "Nombre: no puede estar vacío.";
        }
        if (limpio.length() > 30) {
            return "Nombre: máximo 30 caracteres.";
        }
        if (!NOMBRE.matcher(limpio).matches()) {
            return "Nombre: solo letras, espacios, apóstrofos y guiones.";
        }
        if (!PRECIO.matcher(precioLimpio).matches()) {
            return "Precio: número positivo con máximo 2 decimales.";
        }
        if (Double.parseDouble(precioLimpio) <= 0) {
            return "Precio: debe ser mayor que 0.";
        }
        return null;
    }

    public static boolean esCarpetaValida(String nombre) {
        return CARPETA.matcher(nombre).matches();
    }
}
