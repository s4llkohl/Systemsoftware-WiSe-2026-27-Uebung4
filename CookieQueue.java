public class CookieQueue {
    private final String[] queue;
    private int head = 0;
    private int tail = 0;
    private int count = 0;

    public CookieQueue() {
        this(50);
    }

    public CookieQueue(int capacity) {
        this.queue = new String[capacity];
    }

    public synchronized void putCookieOnStack(String cookie) throws InterruptedException {
        while (count == queue.length) {
            System.out.println("[Queue] Voll! Elf wartet...");
            wait();
        }
        queue[tail] = cookie;
        tail = (tail + 1) % queue.length;
        count++;
        notifyAll();
    }

    public synchronized String[] takeCookieFromStack(int amount) throws InterruptedException {
        while (count < amount) {
            wait();
        }
        String[] taken = new String[amount];
        for (int i = 0; i < amount; i++) {
            taken[i] = queue[head];
            head = (head + 1) % queue.length;
            count--;
        }
        notifyAll();
        return taken;
    }

    public synchronized int getSize() {
        return count;
    }
}
