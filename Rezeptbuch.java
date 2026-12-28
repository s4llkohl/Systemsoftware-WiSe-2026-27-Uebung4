public class Rezeptbuch {
    private int readers = 0;
    private boolean isWriting = false;
    private int version = 1;

    public void readRecipe(String elfName) throws InterruptedException {
        synchronized (this) {
            while (isWriting) {
                wait();
            }
            readers++;
        }

        System.out.println("[Rezeptbuch] " + elfName + " liest Rezept-Version " + version + "...");
        Thread.sleep((long) (Math.random() * 500 + 200));

        synchronized (this) {
            readers--;
            if (readers == 0) {
                notifyAll();
            }
        }
    }

    public void renewRecipe(String chefName) throws InterruptedException {
        synchronized (this) {
            while (readers > 0 || isWriting) {
                wait();
            }
            isWriting = true;
        }

        System.out.println("[Rezeptbuch] " + chefName + " AKTUALISIERT das Rezeptbuch...");
        Thread.sleep((long) (Math.random() * 800 + 400));
        version++;
        System.out.println("[Rezeptbuch] Neue Rezept-Version " + version + " ist fertig!");

        synchronized (this) {
            isWriting = false;
            notifyAll();
        }
    }
}
