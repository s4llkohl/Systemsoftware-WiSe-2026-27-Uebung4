import java.util.concurrent.Semaphore;

public class Bakery {

    private static class Geraete extends Semaphore {
        Geraete(int anzahl) {
            super(anzahl);
        }

        void entfernen() {
            reducePermits(1);
        }
    }

    private Geraete bakingDevices;

    public Bakery(int anzahlGeraete) {
        bakingDevices = new Geraete(anzahlGeraete);
    }

    public void mehrGeraete() {
        bakingDevices.release();
    }

    public void wenigerGeraete() {
        bakingDevices.entfernen();
    }

    public void bakeCookie(String elfsName) {
        try {
            Statistik.wartenBeginnt(Statistik.BACKGERAET);
            bakingDevices.acquire();
            Statistik.wartenEndet(Statistik.BACKGERAET);

            Log.println(elfsName + " backt einen Keks");
            Thread.sleep((int) (Math.random() * 1000));
            Log.println(elfsName + " ist fertig");
            Statistik.keksGebacken();
            bakingDevices.release();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}