package examples.current.fibonacci;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class FibonacciTest {

    @Test
    void test() {
        var fbn = new Fibonacci();

        var seq9 = fbn.sequence(9);

        var expected9 = List.of(0,1,1,2,3,5,8);
        assertEquals(expected9, seq9);

        var seq35 = fbn.sequence(35);

        var expected35 = List.of(0,1,1,2,3,5,8,13,21,34);
        assertEquals(expected35, seq35);
    }

    @Test
    void testSingle() {
        var pair01 = new Fibonacci.Pair(0, 1);
        assertEquals(1, pair01.next().first());
        assertEquals(1, pair01.next().second());

        var pair11 = new Fibonacci.Pair(1, 1);
        assertEquals(1, pair11.next().first());
        assertEquals(2, pair11.next().second());

        var pair12 = new Fibonacci.Pair(1, 2);
        assertEquals(2, pair12.next().first());
        assertEquals(3, pair12.next().second());

        var pair58 = new Fibonacci.Pair(5, 8);
        assertEquals(8, pair58.next().first());
        assertEquals(13, pair58.next().second());
    }

}