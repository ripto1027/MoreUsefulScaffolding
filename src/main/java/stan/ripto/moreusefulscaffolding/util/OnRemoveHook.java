package stan.ripto.moreusefulscaffolding.util;

import java.util.function.Predicate;

public interface OnRemoveHook {
    boolean test(int x, int y);
}
