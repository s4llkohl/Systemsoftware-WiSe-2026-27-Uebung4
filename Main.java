public class Main {

    public static void main(String[] args) {
        int anzahlElfen = 5;
        int anzahlGeraete = 2;
        int anzahlDekorateure = 3;

        Bakery bakery = new Bakery(anzahlGeraete);
        CookieQueue queue = new CookieQueue(); // Standardgröße 50
        Rezeptbuch rezeptbuch = new Rezeptbuch();
        PaketLager lager = new PaketLager();

        for (int i = 1; i <= anzahlElfen; i++) {
            new Elf("Elf " + i, bakery, queue, rezeptbuch).start();
        }
        new Packer(queue, lager).start();
        new ChefElf(rezeptbuch).start();

        // Runder Tisch: ein Werkzeug zwischen je zwei Dekorateuren
        Object[] werkzeuge = new Object[anzahlDekorateure];
        for (int i = 0; i < anzahlDekorateure; i++) {
            werkzeuge[i] = new Object();
        }

        for (int i = 0; i < anzahlDekorateure; i++) {
            String name = "Dekorateur " + (i + 1);
            Object links = werkzeuge[i];
            Object rechts = werkzeuge[(i + 1) % anzahlDekorateure];

            if (i == anzahlDekorateure - 1) {
                new Decorator(name, lager, rechts, links).start(); // Letzter andersherum: kein Deadlock
            } else {
                new Decorator(name, lager, links, rechts).start();
            }
        }
    }
}