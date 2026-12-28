import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

public class Packer extends Thread {
    private final String packerName;
    private final CookieQueue cookieQueue;
    private final BlockingQueue<String> packageQueue;
    private final AtomicInteger packedPackages;
    private volatile boolean running = true;

    public Packer(String packerName, CookieQueue cookieQueue, BlockingQueue<String> packageQueue, AtomicInteger packedPackages) {
        this.packerName = packerName;
        this.cookieQueue = cookieQueue;
        this.packageQueue = packageQueue;
        this.packedPackages = packedPackages;
    }

    public void stopPacker() {
        this.running = false;
        this.interrupt();
    }

    @Override
    public void run() {
        try {
            while (running && !isInterrupted()) {
                String[] cookies = cookieQueue.takeCookieFromStack(5);
                Thread.sleep(400);
                int pkgNum = packedPackages.incrementAndGet();
                String pkg = "Paket #" + pkgNum + " (5 Kekse)";
                System.out.println("[Packer] " + packerName + " hat " + pkg + " verpackt.");
                packageQueue.put(pkg);
            }
        } catch (InterruptedException e) {
            // Beenden
        }
        System.out.println("[Packer] " + packerName + " beendet seine Schicht.");
    }
}