package es.etg.dam;


public class Exposicion {
    
    private String obra;

    public synchronized void exponer (String obraNueva) throws InterruptedException{
        while (obra != null) {
            wait();
        }
        obra = obraNueva;
        System.out.println("Alfarero expone " + obra);
        notify();
    }

    public synchronized void vender () throws InterruptedException{

        while (obra == null) {
            wait();
        }
        System.out.println("El vendedor ha vendido " + obra);
        obra = null;
        notify();
    }
}