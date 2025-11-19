package es.etg.dam;

public class Alfarero implements Runnable {
    private Exposicion exposicion;

    public Alfarero (Exposicion exposicion) { 
    this.exposicion = exposicion;
    }

    @Override
    public void run(){
        for (int i = 1; i <= 10; i++) {
            try {
                exposicion.exponer("obra " + i);
                Thread.sleep(500); 
            } catch (InterruptedException e) {
                System.err.println(e.getMessage());
            }
        }
    }
}
