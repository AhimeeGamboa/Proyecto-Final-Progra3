/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package Clases;

/**
 * Almacena y controla el estado de una promoción,
 * incluyendo su activación, duración y finalización.
 *
 * @author celia y Fernando
 */ 

public class EstadoPromocion {

    private boolean activa = false;
    private int segundosRestantes = 120;
    private boolean completada = false;

    public synchronized boolean estaActiva() {
        return activa;
    }

    public synchronized void activar() {
        activa = true;
        segundosRestantes = 120;
    }

    public synchronized void desactivar() {
        activa = false;
    }

    public synchronized int getSegundosRestantes() {
        return segundosRestantes;
    }

    public synchronized void setSegundosRestantes(int segundos) {
        segundosRestantes = segundos;
    }

    public synchronized boolean estaCompletada() {
        return completada;
    }

    public synchronized void completar() {
        activa = false;
        completada = true;
        segundosRestantes = 0;
    }
}

