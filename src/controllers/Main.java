package controllers;

import java.util.TimerTask;

public class Main {
    public static void main(String[] args) {
        ComandaController comanda = new ComandaController();

        TimerTask sync;
        final long time = (1000);
        java.util.Timer timer = new java.util.Timer();
        try {
            sync = new TimerTask() {
                @Override
                public void run() {
                    comanda.processarPedidoPendenteViaApi();
                }
            };
            timer.scheduleAtFixedRate(sync, 0, time);
        } catch (Exception e) {
            System.out.println("Erro ao inicializar sitema de impressão");
        }
    }
}