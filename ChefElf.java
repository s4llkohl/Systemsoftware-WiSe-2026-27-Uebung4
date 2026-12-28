public class ChefElf extends Thread {

    private Rezeptbuch rezeptbuch;

    public ChefElf(Rezeptbuch rezeptbuch) {
        this.rezeptbuch = rezeptbuch;
    }

    @Override
    public void run() {
        try {
            while (true) {
                Thread.sleep(5000);
                rezeptbuch.renewRecipe();
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}