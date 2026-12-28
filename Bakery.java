import java.util.concurrent.Semaphore;

public class Bakery {

    private Semaphore bakingDevices;

    public Bakery(int anzahlGeraete) {
        bakingDevices = new Semaphore(anzahlGeraete);
    }

    public void bakeCookie(String elfsName) {
        try {
            bakingDevices.acquire();
            System.out.println(elfsName + " backt einen Keks");
            Thread.sleep((int) (Math.random() * 1000));
            System.out.println(elfsName + " ist fertig");
            bakingDevices.release();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}