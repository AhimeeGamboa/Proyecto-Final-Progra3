/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


package Clases;

import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import java.awt.Color;

/**
 * Actualiza visualmente el cronómetro de la promoción,
 * mostrando el tiempo restante y los cambios de estado.
 *
 * @author celia y Fernando
 */

public class ActualizadorInterfaz implements Runnable {

    private JTextField cronometro;
    private EstadoPromocion estado;
    private volatile boolean ejecutando = true;
    private Color colorOriginal;
    private boolean promocionAnterior = false;
    private boolean finalAnterior = false;

    public ActualizadorInterfaz(JTextField cronometro, EstadoPromocion estado) {
        this.cronometro = cronometro;
        this.estado = estado;
        this.colorOriginal = cronometro.getBackground();
    }

    @Override
    public void run() {

        while (ejecutando) {

            int segundos = estado.getSegundosRestantes();
            boolean activa = estado.estaActiva();
            boolean completada = estado.estaCompletada();
            
            if (activa && !promocionAnterior) {
                promocionAnterior = true;

                SwingUtilities.invokeLater(() -> {
                    javax.swing.JOptionPane.showMessageDialog(
                        null,
                        "¡La promoción ha comenzado!\nObtén un 20% de descuento en tus compras.",
                        "Promoción activa",
                        javax.swing.JOptionPane.INFORMATION_MESSAGE
                    );
                });
            }

            if (completada && !finalAnterior) {
                finalAnterior = true;

                SwingUtilities.invokeLater(() -> {
                    javax.swing.JOptionPane.showMessageDialog(
                        null,
                        "La promoción ha terminado.",
                        "Promoción finalizada",
                        javax.swing.JOptionPane.INFORMATION_MESSAGE
                    );
                });
            }

            SwingUtilities.invokeLater(() -> {

                if (completada) {
                    cronometro.setText("Completado");
                    cronometro.setBackground(colorOriginal);

                } else {
                    int minutos = segundos / 60;
                    int segundosRestantes = segundos % 60;

                    cronometro.setText(
                        String.format("%02d:%02d", minutos, segundosRestantes)
                    );

                    if (activa) {
                        cronometro.setBackground(new Color(187, 189, 99));
                    } else {
                        cronometro.setBackground(colorOriginal);
                    }
                }

            });

            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    public void detener() {
        ejecutando = false;
    }
}
