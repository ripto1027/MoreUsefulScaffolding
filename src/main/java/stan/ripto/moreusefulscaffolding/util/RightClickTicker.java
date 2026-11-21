package stan.ripto.moreusefulscaffolding.util;

public class RightClickTicker {
    private static final int TICKER_DELAY = 1;
    private static int delay = 0;

    public static void tick() {
        if (delay > 0) {
            delay--;
        }
    }

    public static void run() {
        if (delay > 0) return;

    }
}
