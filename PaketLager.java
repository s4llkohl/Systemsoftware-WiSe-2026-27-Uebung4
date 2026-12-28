import java.util.LinkedList;

public class PaketLager {

    private LinkedList<Integer> pakete = new LinkedList<>();

    public synchronized void putPaket(int paket) {
        pakete.addLast(paket);
        notifyAll();
    }

    public synchronized int takePaket() throws InterruptedException {
        while (pakete.isEmpty()) {
            wait();
        }
        return pakete.removeFirst();
    }
}