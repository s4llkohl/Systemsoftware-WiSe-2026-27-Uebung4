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
        while (anzahl == kekse.length) {
            System.out.println("Queue voll, " + keks + " wartet");
            wait();
        }
        kekse[(anfang + anzahl) % kekse.length] = keks;
        anzahl++;
        System.out.println(keks + " liegt in der Queue (" + anzahl + ")");
        notifyAll();
    }

    public synchronized String[] takeCookieFromStack() throws InterruptedException {
        while (anzahl < 5) {
            wait();
        }
        String[] paket = new String[5];
        for (int i = 0; i < 5; i++) {
            paket[i] = kekse[anfang];
            anfang = (anfang + 1) % kekse.length;
            anzahl--;
        }
        notifyAll();
        return paket;
    }
}