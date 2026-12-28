public class Rezeptbuch {

    private int version = 1;
    private int leser = 0;
    private boolean chefWartet = false;

    public int readRecipe() throws InterruptedException {
        Statistik.wartenBeginnt(Statistik.REZEPTBUCH);
        synchronized (this) {
            while (chefWartet) {
                wait();
            }
            leser++;
            Log.println("Rezeptbuch wird gelesen (Leser: " + leser + ")");
        }
        Statistik.wartenEndet(Statistik.REZEPTBUCH);

        Thread.sleep(300);

        synchronized (this) {
            leser--;
            notifyAll();
            return version;
        }
    }

    public synchronized void renewRecipe() throws InterruptedException {
        chefWartet = true;
        Statistik.wartenBeginnt(Statistik.REZEPTBUCH);
        while (leser > 0) {
            wait();
        }
        Statistik.wartenEndet(Statistik.REZEPTBUCH);

        Log.println("Chef-Elf ändert das Rezept");
        Thread.sleep(500);
        version++;
        Log.println("Neues Rezept: Version " + version);
        chefWartet = false;
        notifyAll();
    }
}