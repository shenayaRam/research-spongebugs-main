public class Debug {
    private final boolean debug;
    private final int debLev;

    public Debug(boolean debug, int debLev) {
        this.debug = debug;
        this.debLev = debLev;
    }

    public static void print(String stringa) {
        if (debug) {
            System.out.println(stringa);
        }
    }

    public static void print(String stringa, int level) {
        if (debug && level >= debLev) {
            System.out.println(stringa);
        }
    }
}