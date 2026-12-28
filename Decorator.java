public class Decorator extends Arbeiter {

    private String name;
    private PaketLager lager;
    private Werkzeug links;
    private volatile Werkzeug rechts; // ändert sich, wenn ein Nachbar kommt oder geht

    public Decorator(String name, PaketLager lager, Werkzeug links, Werkzeug rechts) {
        this.name = name;
        this.lager = lager;
        this.links = links;
        this.rechts = rechts;
    }

    public Werkzeug getLinks() {
        return links;
    }

    public void setRechts(Werkzeug rechts) {
        this.rechts = rechts;
    }

    @Override
    public void run() {
        try {
            while (aktiv) {
                int paket = lager.takePaket();
                Log.println(name + " hat Paket " + paket + " und wartet auf Werkzeug");

                // Immer zuerst das Werkzeug mit der kleineren Nummer: kein Deadlock
                Werkzeug erstes = links;
                Werkzeug zweites = rechts;
                if (erstes.nummer > zweites.nummer) {
                    Werkzeug tausch = erstes;
                    erstes = zweites;
                    zweites = tausch;
                }

                Statistik.wartenBeginnt(Statistik.WERKZEUG);
                synchronized (erstes) {
                    synchronized (zweites) {
                        Statistik.wartenEndet(Statistik.WERKZEUG);
                        Log.println(name + " beschriftet Paket " + paket);
                        Thread.sleep(2000);
                        Log.println(name + " ist fertig mit Paket " + paket);
                        Statistik.paketDekoriert();
                    }
                }
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}