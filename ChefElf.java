public class ChefElf extends Thread {
    private final Rezeptbuch rezeptbuch;
    private volatile boolean running = true;

    public ChefElf(Rezeptbuch rezeptbuch) {
        this.rezeptbuch = rezeptbuch;
    }

    public void stopChef() {
        this.running = false;
        this.interrupt();
    }

    @Override
    public void run() {
        try {
            while (running && !isInterrupted()) {
                Thread.sleep(5000); // Aktualisiert alle 5 Sekunden
                rezeptbuch.renewRecipe("Chef-Elf");
            }
        } catch (InterruptedException e) {
            // Beenden
        }
    }
}