public class Decorator extends Thread {

    private String name;
    private PaketLager lager;
    private Object werkzeug1;
    private Object werkzeug2;

    public Decorator(String name, PaketLager lager, Object werkzeug1, Object werkzeug2) {
        this.name = name;
        this.lager = lager;
        this.werkzeug1 = werkzeug1;
        this.werkzeug2 = werkzeug2;
    }

    @Override
    public void run() {
        try {
            while (true) {
                int paket = lager.takePaket();
                System.out.println(name + " hat Paket " + paket + " und wartet auf Werkzeug");
                synchronized (werkzeug1) {
                    synchronized (werkzeug2) {
                        System.out.println(name + " beschriftet Paket " + paket);
                        Thread.sleep(2000);
                        System.out.println(name + " ist fertig mit Paket " + paket);
                    }
                }
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}