public class CookieQueue {

    private String[] kekse;
    private int anfang = 0;
    private int anzahl = 0;

    public CookieQueue() {
        this(50);
    }

    public CookieQueue(int n) {
        kekse = new String[n];
    }

    public synchronized void putCookieOnStack(String keks) throws InterruptedException {
        Statistik.wartenBeginnt(Statistik.QUEUE_VOLL);
        while (anzahl == kekse.length) {
            wait();
        }
        Statistik.wartenEndet(Statistik.QUEUE_VOLL);

        kekse[(anfang + anzahl) % kekse.length] = keks;
        anzahl++;
        Log.println(keks + " liegt in der Queue (" + anzahl + ")");
        notifyAll();
    }

    public synchronized String[] takeCookieFromStack() throws InterruptedException {
        Statistik.wartenBeginnt(Statistik.KEKSE);
        while (anzahl < 5) {
            wait();
        }
        Statistik.wartenEndet(Statistik.KEKSE);

        String[] paket = new String[5];
        for (int i = 0; i < 5; i++) {
            paket[i] = kekse[anfang];
            anfang = (anfang + 1) % kekse.length;
            anzahl--;
        }
        notifyAll();
        return paket;
    }

    public synchronized int getAnzahl() {
        return anzahl;
    }
}