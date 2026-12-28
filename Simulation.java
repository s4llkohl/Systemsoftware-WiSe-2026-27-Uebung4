import java.util.LinkedList;

public class Simulation {

    private int geraete = 2;
    private Bakery bakery = new Bakery(geraete);
    private CookieQueue queue = new CookieQueue();
    private Rezeptbuch rezeptbuch = new Rezeptbuch();
    private PaketLager lager = new PaketLager();

    private LinkedList<Elf> elfen = new LinkedList<>();
    private LinkedList<Packer> packer = new LinkedList<>();
    private LinkedList<Decorator> dekorateure = new LinkedList<>();

    public Simulation() {
        for (int i = 0; i < 5; i++) {
            mehrElfen();
        }
        mehrPacker();
        for (int i = 0; i < 3; i++) {
            mehrDekorateure();
        }
        new ChefElf(rezeptbuch).start();
    }

    public void mehrElfen() {
        Elf elf = new Elf("Elf " + (elfen.size() + 1), bakery, queue, rezeptbuch);
        elfen.add(elf);
        elf.start();
    }

    public void wenigerElfen() {
        if (elfen.size() > 1) {
            elfen.removeLast().beenden();
        }
    }

    public void mehrGeraete() {
        geraete++;
        bakery.mehrGeraete();
    }

    public void wenigerGeraete() {
        if (geraete > 1) {
            geraete--;
            bakery.wenigerGeraete();
        }
    }

    public void mehrPacker() {
        Packer p = new Packer("Packer " + (packer.size() + 1), queue, lager);
        packer.add(p);
        p.start();
    }

    public void wenigerPacker() {
        if (packer.size() > 1) {
            packer.removeLast().beenden();
        }
    }

    // Der Neue setzt sich mit einem neuen Werkzeug zwischen den Letzten und den Ersten
    public void mehrDekorateure() {
        Werkzeug neu = new Werkzeug();
        Werkzeug rechts = neu;
        if (!dekorateure.isEmpty()) {
            rechts = dekorateure.getFirst().getLinks();
            dekorateure.getLast().setRechts(neu);
        }
        Decorator d = new Decorator("Dekorateur " + (dekorateure.size() + 1), lager, neu, rechts);
        dekorateure.add(d);
        d.start();
    }

    // Der Letzte geht und nimmt sein linkes Werkzeug mit
    public void wenigerDekorateure() {
        if (dekorateure.size() > 3) {
            dekorateure.removeLast().beenden();
            dekorateure.getLast().setRechts(dekorateure.getFirst().getLinks());
        }
    }

    public void status() {
        System.out.println("Elfen: " + elfen.size() + ", Backgeräte: " + geraete
                + ", Packer: " + packer.size() + ", Dekorateure: " + dekorateure.size()
                + " | Kekse in Queue: " + queue.getAnzahl() + ", Pakete im Lager: " + lager.getAnzahl());
    }
}