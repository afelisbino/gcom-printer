package controllers;

import java.util.TimerTask;

public class Main {
    public static void main(String[] args) {
    	System.setProperty("https.protocols", "TLSv1,TLSv1.1,TLSv1.2");
    	
        ComandaController comanda = new ComandaController();

        try {
        	TimerTask sync;
            final long time = (1000);
            java.util.Timer timer = new java.util.Timer();
            sync = new TimerTask() {
                @Override
                public void run() {
                    comanda.processarPedidoPendenteViaApi();
                }
            };
            timer.scheduleAtFixedRate(sync, 0, time);
        } catch (Exception e) {
        	
            System.out.println("Erro ao inicializar sitema de impressão");
            e.printStackTrace();
        }
    }
}