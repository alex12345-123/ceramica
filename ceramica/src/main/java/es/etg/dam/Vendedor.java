package es.etg.dam;

public class Vendedor implements Runnable{
    private Exposicion exposicion;


    public Vendedor (Exposicion exposicion) {
        this.exposicion=exposicion;
    }

    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            try {
                exposicion.vender();
                Thread.sleep(500); 
            } catch (InterruptedException e) {
                System.err.println(e.getMessage());
            }
        }
    }
}