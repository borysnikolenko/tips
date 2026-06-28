package examples.puzzles.fibonacci;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiFunction;

class Fibonacci {

    List<Pair> upTo(int max) {

        var res = new ArrayList<Pair>();
        var pair = new Pair(0, 1);

        do {
            res.add(pair);
            pair = pair.next();
        } while (pair.current <= max);

        return res;
    }

    record Pair(int previous, int current) {
        Pair next() {
            return new Pair(current, previous + current);
        }
    }

}
