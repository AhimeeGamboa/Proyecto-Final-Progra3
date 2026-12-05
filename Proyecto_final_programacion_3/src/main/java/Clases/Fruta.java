package Clases;

/**
 * Representa una fruta disponible en el sistema de gestión de la tienda.
 * Almacena su identificador, nombre, precio y estado de actividad.
 *
 * @author Celia & Fernando
 */
public class Fruta {

    private int id;
    private String nombre;
    private double precio;
    private boolean activo;

    public Fruta(int id, String nombre, double precio) {
        this(id, nombre, precio, true);
    }

        /**
     * Crea una fruta y la establece como activa por defecto.
     *
     * @param id identificador de la fruta
     * @param nombre nombre de la fruta
     * @param precio precio de la fruta
     */
    
    public Fruta(int id, String nombre, double precio, boolean activo) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.activo = activo;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

     /**
     * Devuelve una representación textual de la fruta,
     * incluyendo su nombre y precio.
     *
     * @return nombre y precio de la fruta
     */
    
    @Override
    public String toString() {
        return nombre + " - $" + precio;
    }
}
