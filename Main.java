import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Simulation sim = new Simulation();

        System.out.println("Befehle (mit Enter bestätigen):");
        System.out.println("  e+ e-  Elfen        g+ g-  Backgeräte");
        System.out.println("  p+ p-  Packer       d+ d-  Dekorateure (mindestens 3)");
        System.out.println("  s  Statistik        l  Protokoll an/aus        x  Ende");

        Scanner scanner = new Scanner(System.in);
        while (scanner.hasNextLine()) {
            switch (scanner.nextLine().trim()) {
                case "e+": sim.mehrElfen(); break;
                case "e-": sim.wenigerElfen(); break;
                case "g+": sim.mehrGeraete(); break;
                case "g-": sim.wenigerGeraete(); break;
                case "p+": sim.mehrPacker(); break;
                case "p-": sim.wenigerPacker(); break;
                case "d+": sim.mehrDekorateure(); break;
                case "d-": sim.wenigerDekorateure(); break;
                case "s": Statistik.ausgeben(); break;
                case "l": Log.an = !Log.an; break;
                case "x": System.exit(0);
                default: System.out.println("Unbekannter Befehl");
            }
            sim.status();
        }
        System.exit(0);
    }
}
