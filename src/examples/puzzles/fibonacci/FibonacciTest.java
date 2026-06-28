package examples.puzzles.fibonacci;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FibonacciTest {

    @Test
    void upTo() {
        var res = new Fibonacci().upTo(40000000);
        System.out.println("");
    }
}