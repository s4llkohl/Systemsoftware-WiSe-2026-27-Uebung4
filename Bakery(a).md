public class Bakery {

    public synchronized void bakeCookie(String elfsName) {
        System.out.println(elfsName + " backt einen Keks");
        try {
            Thread.sleep((int) (Math.random() * 1000)); 
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println(elfsName + " ist fertig");
    }
}