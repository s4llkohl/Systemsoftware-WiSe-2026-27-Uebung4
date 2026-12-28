public class Packer extends Arbeiter {

    private String name;
    private CookieQueue queue;
    private PaketLager lager;

    public Packer(String name, CookieQueue queue, PaketLager lager) {
        this.name = name;
        this.queue = queue;
        this.lager = lager;
    }

    @Override
    public void run() {
        try {
            while (aktiv) {
                String[] paket = queue.takeCookieFromStack();
                int nummer = lager.neueNummer();
                Log.println(name + " hat Paket " + nummer + " verpackt: " + String.join(", ", paket));
                Statistik.kekseVerpackt();
                lager.putPaket(nummer);
                Thread.sleep(1000);
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}