package examples.raw;

import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class StrReverse {

    String reverse(String input) {
        String sb;
        var arr = input.toCharArray();
        var size = arr.length - 1;

        sb = IntStream.iterate(size, i -> i >= 0, i -> i - 1).mapToObj(i -> String.valueOf(arr[i])).collect(Collectors.joining());

        return sb;
    }

}
