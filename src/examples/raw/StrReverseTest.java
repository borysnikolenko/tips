package examples.raw;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StrReverseTest {

    @Test
    void reverse() {
        var rev = new StrReverse().reverse("ABCDEFG");
        System.out.println(rev);
    }
}