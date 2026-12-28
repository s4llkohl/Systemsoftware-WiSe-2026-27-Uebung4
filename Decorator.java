import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicInteger;

public class Decorator extends Thread {
    private final int id;
    private final Semaphore leftTool;
    private final Semaphore rightTool;
    private final BlockingQueue<String> packageQueue;
    private final AtomicInteger decoratedPackages;
    private volatile boolean running = true;

    public Decorator(int id, Semaphore leftTool, Semaphore rightTool, BlockingQueue<String> packageQueue, AtomicInteger decoratedPackages) {
        this.id = id;
        this.leftTool = leftTool;
        this.rightTool = rightTool;
        this.packageQueue = packageQueue;
        this.decoratedPackages = decoratedPackages;
    }

    public void stopDecorator() {
        this.running = false;
        this.interrupt();
    }

    @Override
    public void run() {
        try {
            while (running && !isInterrupted()) {
                String pkg = packageQueue.take();

                // Deadlock verhindern
                Semaphore first = (id == 0) ? rightTool : leftTool;
                Semaphore second = (id == 0) ? leftTool : rightTool;

                first.acquire();
                try {
                    second.acquire();
                    try {
                        System.out.println("[Decorator " + id + "] dekoriert " + pkg + "...");
                        Thread.sleep((long) (Math.random() * 600 + 300));
                        decoratedPackages.incrementAndGet();
                        System.out.println("[Decorator " + id + "] ist FERTIG mit " + pkg + "!");
                    } finally {
                        second.release();
                    }
                } finally {
                    first.release();
                }
            }
        } catch (InterruptedException e) {
            // Beenden
        }
        System.out.println("[Decorator " + id + "] legt die Werkzeuge weg.");
    }
}
