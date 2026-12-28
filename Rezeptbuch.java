public class Rezeptbuch {

    private int version = 1;
    private int leser = 0;

    public int readRecipe() throws InterruptedException {
        synchronized (this) {
            leser++;
            System.out.println("Rezeptbuch wird gelesen (Leser: " + leser + ")");
        }

        Thread.sleep(300);

        synchronized (this) {
            leser--;
            notifyAll();
            return version;
        }
    }

    public synchronized void renewRecipe() throws InterruptedException {
        while (leser > 0) {
            System.out.println("Chef-Elf wartet (Leser: " + leser + ")");
            wait();
        }
        System.out.println("Chef-Elf ändert das Rezept");
        Thread.sleep(500);
        version++;
        System.out.println("Neues Rezept: Version " + version);
    }
}