public class Elf extends Thread {

    private String elfsName;
    private Bakery bakery;
    private CookieQueue queue;
    private Rezeptbuch rezeptbuch;

    public Elf(String elfsName, Bakery bakery, CookieQueue queue, Rezeptbuch rezeptbuch) {
        this.elfsName = elfsName;
        this.bakery = bakery;
        this.queue = queue;
        this.rezeptbuch = rezeptbuch;
    }

    @Override
    public void run() {
        try {
            for (int i = 0; i < 3; i++) {
                int version = rezeptbuch.readRecipe();
                System.out.println(elfsName + " hat Rezept Version " + version + " gelesen und wartet");
                bakery.bakeCookie(elfsName);
                queue.putCookieOnStack("Keks von " + elfsName);
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}