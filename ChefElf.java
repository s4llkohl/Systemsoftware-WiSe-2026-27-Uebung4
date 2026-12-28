public class ChefElf extends Thread {

    private Rezeptbuch rezeptbuch;

    public ChefElf(Rezeptbuch rezeptbuch) {
        this.rezeptbuch = rezeptbuch;
    }

    @Override
    public void run() {
        try {
            for (int i = 0; i < 3; i++) {
                Thread.sleep(1000);
                rezeptbuch.renewRecipe();
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}