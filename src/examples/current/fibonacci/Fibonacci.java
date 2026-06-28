package examples.current.fibonacci;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

class Fibonacci {

    List<Integer> sequence(int limit) {
        return Stream.iterate(new Pair(0, 1), pair -> pair.first <= limit, Pair::next)
                .map(pair -> pair.first)
                .collect(Collectors.toCollection(ArrayList::new));
    }

    record Pair(int first, int second) {
        Pair next() {
            var nextNumber = first + second;
            return new Pair(second, nextNumber);
        }
    }

}