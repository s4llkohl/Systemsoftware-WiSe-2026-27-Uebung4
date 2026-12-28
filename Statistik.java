public class Statistik {

    public static final int REZEPTBUCH = 0;
    public static final int BACKGERAET = 1;
    public static final int QUEUE_VOLL = 2;
    public static final int KEKSE = 3;
    public static final int PAKET = 4;
    public static final int WERKZEUG = 5;

    private static final String[] ORTE = {
            "Elf/Chef: Rezeptbuch", "Elf: Backgerät", "Elf: Queue voll",
            "Packer: zu wenig Kekse", "Dekorateur: kein Paket", "Dekorateur: Werkzeug"
    };

    private static long start = System.currentTimeMillis();
    private static long letzte = start;

    private static int gebacken, verpackt, dekoriert;
    private static int gebackenAlt, verpacktAlt, dekoriertAlt;

    private static long[] summe = new long[ORTE.length]; // Wartezeit in ms
    private static long[] summeAlt = new long[ORTE.length];
    private static int[] wartend = new int[ORTE.length]; // wer wartet gerade?

    public static synchronized void keksGebacken() {
        gebacken++;
    }

    public static synchronized void kekseVerpackt() {
        verpackt += 5;
    }

    public static synchronized void paketDekoriert() {
        dekoriert++;
    }

    public static synchronized void wartenBeginnt(int ort) {
        summe[ort] -= System.currentTimeMillis();
        wartend[ort]++;
    }

    public static synchronized void wartenEndet(int ort) {
        summe[ort] += System.currentTimeMillis();
        wartend[ort]--;
    }

    public static synchronized void ausgeben() {
        long jetzt = System.currentTimeMillis();
        double sekGesamt = Math.max(1, jetzt - start) / 1000.0;
        double sekNeu = Math.max(1, jetzt - letzte) / 1000.0;

        System.out.printf("%n%-24s %8s %12s %14s%n", "Durchsatz", "Anzahl", "pro s gesamt", "pro s seit zul.");
        zeile("Kekse gebacken", gebacken, gebackenAlt, sekGesamt, sekNeu);
        zeile("Kekse verpackt", verpackt, verpacktAlt, sekGesamt, sekNeu);
        zeile("Pakete dekoriert", dekoriert, dekoriertAlt, sekGesamt, sekNeu);

        System.out.printf("%n%-24s %8s %12s %14s%n", "Wartezeit", "gesamt", "seit zuletzt", "warten gerade");
        int maxOrt = 0;
        long maxZeit = -1;
        for (int i = 0; i < ORTE.length; i++) {
            long gesamt = summe[i] + wartend[i] * jetzt;
            long neu = gesamt - summeAlt[i];
            System.out.printf("%-24s %6.1f s %10.1f s %14d%n", ORTE[i], gesamt / 1000.0, neu / 1000.0, wartend[i]);
            if (neu > maxZeit) {
                maxZeit = neu;
                maxOrt = i;
            }
            summeAlt[i] = gesamt;
        }
        System.out.println("Größte Wartezeit seit zuletzt: " + ORTE[maxOrt]);

        gebackenAlt = gebacken;
        verpacktAlt = verpackt;
        dekoriertAlt = dekoriert;
        letzte = jetzt;
    }

    private static void zeile(String name, int neu, int alt, double sekGesamt, double sekNeu) {
        System.out.printf("%-24s %8d %12.2f %14.2f%n", name, neu, neu / sekGesamt, (neu - alt) / sekNeu);
    }
}