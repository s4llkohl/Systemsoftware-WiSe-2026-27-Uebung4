import java.util.LinkedList;

public class PaketLager {

    private LinkedList<Integer> pakete = new LinkedList<>();
    private int nummer = 0;

    public synchronized int neueNummer() {
        nummer++;
        return nummer;
    }

    public synchronized void putPaket(int paket) {
        pakete.addLast(paket);
        notifyAll();
    }

    public synchronized int takePaket() throws InterruptedException {
        Statistik.wartenBeginnt(Statistik.PAKET);
        while (pakete.isEmpty()) {
            wait();
        }
        Statistik.wartenEndet(Statistik.PAKET);
        return pakete.removeFirst();
    }

    public synchronized int getAnzahl() {
        return pakete.size();
    }
}