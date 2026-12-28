public class Elf extends Thread {
    private final String elfName;
    private final Bakery bakery;
    private final CookieQueue cookieQueue;
    private final Rezeptbuch rezeptbuch;
    private volatile boolean running = true;

    public Elf(String elfName, Bakery bakery, CookieQueue cookieQueue, Rezeptbuch rezeptbuch) {
        this.elfName = elfName;
        this.bakery = bakery;
        this.cookieQueue = cookieQueue;
        this.rezeptbuch = rezeptbuch;
    }

    public void stopElf() {
        this.running = false;
        this.interrupt();
    }

    @Override
    public void run() {
        try {
            while (running && !isInterrupted()) {
                // Aufgabe d
                rezeptbuch.readRecipe(elfName);
                // Aufgabe a & b
                String cookie = bakery.bakeCookie(elfName);
                // Aufgabe c
                cookieQueue.putCookieOnStack(cookie);
            }
        } catch (InterruptedException e) {
            // Beenden
        }
        System.out.println("[Elf] " + elfName + " geht in den Feierabend.");
    }
}
