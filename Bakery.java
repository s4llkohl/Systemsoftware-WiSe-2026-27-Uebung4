import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class Bakery {
    private final Semaphore bakingDevices;
    private int totalDevices;

    public final AtomicInteger bakedCookies = new AtomicInteger(0);
    public final AtomicLong totalBakingWaitTimeMs = new AtomicLong(0);

    public Bakery(int initialDevices) {
        this.totalDevices = initialDevices;
        this.bakingDevices = new Semaphore(initialDevices, true);
    }

    public String bakeCookie(String elfsName) throws InterruptedException {
        long startWait = System.currentTimeMillis();
        System.out.println("[Bakery] \" + elfsName + \" wartet auf ein Backgerät... (Frei: \" + bakingDevices.availablePermits() + \")");

        bakingDevices.acquire();
        long waitTime = System.currentTimeMillis() - startWait;
        totalBakingWaitTimeMs.addAndGet(waitTime);

        try {
            System.out.println("[Bakery] " + elfsName + " bäckt einen Keks.");
            Thread.sleep((long) (Math.random() * 1000)); // Bis zu 1 Sekunde
            int count = bakedCookies.incrementAndGet();
            return "Keks #" + count + " (von " + elfsName + ")";
        } finally {
            bakingDevices.release();
        }
    }

    // dynamische Anpassung für Aufgabe f
    public synchronized void addBakingDevice() {
        bakingDevices.release();
        totalDevices++;
        System.out.println("[System] Ein Backgerät hinzugefügt. Gesamt: " + totalDevices);
    }

    public synchronized void removeBakingDevice() {
        if (totalDevices > 1) {
            try {
                bakingDevices.acquire();
                totalDevices--;
                System.out.println("[System] Ein Backgerät entfernt. Gesamt: " + totalDevices);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
