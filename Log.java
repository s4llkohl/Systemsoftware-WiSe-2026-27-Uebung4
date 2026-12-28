public class Log {

    public static volatile boolean an = false;

    public static void println(String text) {
        if (an) {
            System.out.println(text);
        }
    }
}