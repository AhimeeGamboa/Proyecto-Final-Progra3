/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


package Clases;

/**
 * Controla el tiempo de espera, la activación y la finalización
 * de una promoción mediante un hilo de ejecución.
 *
 * @author celia
 */

public class TemporizadorPromocion extends Thread {

    private EstadoPromocion estado;
    private volatile boolean ejecutando = true;

    public TemporizadorPromocion(EstadoPromocion estado) {
        this.estado = estado;
    }

    @Override
    public void run() {

        try {
            // Primera etapa: cuenta regresiva antes de la oferta
            cuentaRegresiva();

            if (!ejecutando) {
                return;
            }

            // Segunda etapa: activar promoción
            estado.activar();

            cuentaRegresiva();

            if (!ejecutando) {
                return;
            }

            // Finalizar promoción
            estado.completar();

        } catch (InterruptedException e) {
            estado.desactivar();
            Thread.currentThread().interrupt();
        }
    }

    private void cuentaRegresiva() throws InterruptedException {
        for (int segundos = 120; segundos > 0 && ejecutando; segundos--) {

            estado.setSegundosRestantes(segundos);

            Thread.sleep(1000);
        }

        if (ejecutando) {
            estado.setSegundosRestantes(0);
        }
    }

    public void detener() {
        ejecutando = false;
        interrupt();
    }
}
