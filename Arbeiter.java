public class Arbeiter extends Thread {

    protected volatile boolean aktiv = true;

    public void beenden() {
        aktiv = false;
    }
}