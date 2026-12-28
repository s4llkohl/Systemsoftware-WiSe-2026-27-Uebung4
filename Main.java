import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicInteger;

public class Main {
    public static void main(String[] args) {
        Bakery bakery = new Bakery(2);
        CookieQueue cookieQueue = new CookieQueue(50);
        Rezeptbuch rezeptbuch = new Rezeptbuch();
        BlockingQueue<String> packageQueue = new LinkedBlockingQueue<>();

        AtomicInteger packedPackages = new AtomicInteger(0);
        AtomicInteger decoratedPackages = new AtomicInteger(0);

        List<Elf> elves = new ArrayList<>();
        List<Packer> packers = new ArrayList<>();
        List<Decorator> decorators = new ArrayList<>();

        long startTime = System.currentTimeMillis();

        ChefElf chef = new ChefElf(rezeptbuch);
        chef.start();

        // Aufgabe a
        for (int i = 1; i <= 5; i++) {
            Elf elf = new Elf("Elf-" + i, bakery, cookieQueue, rezeptbuch);
            elves.add(elf);
            elf.start();
        }

        // Aufgabe c
        for (int i = 1; i <= 2; i++) {
            Packer packer = new Packer("Packer-" + i, cookieQueue, packageQueue, packedPackages);
            packers.add(packer);
            packer.start();
        }

        // Aufgabe e
        int numDecorators = 3;
        Semaphore[] tools = new Semaphore[numDecorators];
        for (int i = 0; i < numDecorators; i++) {
            tools[i] = new Semaphore(1);
        }
        for (int i = 0; i < numDecorators; i++) {
            Decorator d = new Decorator(i, tools[i], tools[(i + 1) % numDecorators], packageQueue, decoratedPackages);
            decorators.add(d);
            d.start();
        }

        // Aufgabe f
        Scanner scanner = new Scanner(System.in);
        System.out.println("Befehle: +elf, -elf, +device, -device, stats, exit");

        while (true) {
            String cmd = scanner.nextLine().trim();
            if (cmd.equals("+elf")) {
                Elf elf = new Elf("Elf-" + (elves.size() + 1), bakery, cookieQueue, rezeptbuch);
                elves.add(elf);
                elf.start();
            } else if (cmd.equals("-elf") && !elves.isEmpty()) {
                elves.remove(elves.size() - 1).stopElf();
            } else if (cmd.equals("+device")) {
                bakery.addBakingDevice();
            } else if (cmd.equals("-device")) {
                bakery.removeBakingDevice();
            } else if (cmd.equals("stats")) {
                double elapsedSec = (System.currentTimeMillis() - startTime) / 1000.0;
                int baked = bakery.bakedCookies.get();
                double avgWait = baked > 0 ? bakery.totalBakingWaitTimeMs.get() / (double) baked : 0;
                System.out.printf("=== STATISTIK (%.1f s) ===%n", elapsedSec);
                System.out.printf("Gebackene Kekse: %d (Ø %.2f Kekse/s)%n", baked, baked / elapsedSec);
                System.out.printf("Ø Wartezeit aufs Backgerät: %.0f ms%n", avgWait);
                System.out.printf("Queue-Füllstand (Kekse): %d/50%n", cookieQueue.getSize());
                System.out.printf("Verpackte Pakete: %d | Dekorierte Pakete: %d%n", packedPackages.get(), decoratedPackages.get());
            } else if (cmd.equals("exit")) {
                chef.stopChef();
                elves.forEach(Elf::stopElf);
                packers.forEach(Packer::stopPacker);
                decorators.forEach(Decorator::stopDecorator);
                break;
            }
        }
        scanner.close();
    }
}