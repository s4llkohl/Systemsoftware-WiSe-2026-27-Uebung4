public class Packer extends Thread {

    private CookieQueue queue;
    private PaketLager lager;
    private int pakete = 0;

    public Packer(CookieQueue queue, PaketLager lager) {
        this.queue = queue;
        this.lager = lager;
    }

    @Override
    public void run() {
        try {
            while (true) {
                String[] paket = queue.takeCookieFromStack();
                pakete++;
                System.out.println("Paket " + pakete + " verpackt: " + String.join(", ", paket));
                lager.putPaket(pakete);
                Thread.sleep(1000); // Verpacken dauert
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}