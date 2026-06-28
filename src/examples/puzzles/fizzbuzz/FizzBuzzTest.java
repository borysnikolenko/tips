package examples.puzzles.fizzbuzz;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

//FizzBuzz:

//Print numbers from 1 to 100, but:

//if divisible by 3 → print "Fizz"
//if divisible by 5 → print "Buzz"
//if divisible by both 3 and 5 → print "FizzBuzz"

//otherwise → print the number
class FizzBuzzTest {

    @Test
    void resolve() {
        FizzBuzz fizzBuzz = new FizzBuzz();
        fizzBuzz.execute();

        assertEquals("1", fizzBuzz.numberToString(1));
        assertEquals("2", fizzBuzz.numberToString(2));
        assertEquals("4", fizzBuzz.numberToString(4));
        assertEquals("7", fizzBuzz.numberToString(7));
        assertEquals("8", fizzBuzz.numberToString(8));
        assertEquals("11", fizzBuzz.numberToString(11));
        assertEquals("13", fizzBuzz.numberToString(13));


        assertEquals("Fizz", fizzBuzz.numberToString(3));
        assertEquals("Fizz", fizzBuzz.numberToString(6));
        assertEquals("Fizz", fizzBuzz.numberToString(9));
        assertEquals("Fizz", fizzBuzz.numberToString(12));
        assertEquals("Fizz", fizzBuzz.numberToString(24));

        assertEquals("Buzz", fizzBuzz.numberToString(5));
        assertEquals("Buzz", fizzBuzz.numberToString(10));
        assertEquals("Buzz", fizzBuzz.numberToString(20));
        assertEquals("Buzz", fizzBuzz.numberToString(25));
        assertEquals("Buzz", fizzBuzz.numberToString(35));
        assertEquals("Buzz", fizzBuzz.numberToString(40));assertEquals("FizzBuzz", fizzBuzz.numberToString(15));


        assertEquals("FizzBuzz", fizzBuzz.numberToString(30));
        assertEquals("FizzBuzz", fizzBuzz.numberToString(45));
        assertEquals("FizzBuzz", fizzBuzz.numberToString(60));
        assertEquals("FizzBuzz", fizzBuzz.numberToString(75));
        assertEquals("FizzBuzz", fizzBuzz.numberToString(90));
    }

}