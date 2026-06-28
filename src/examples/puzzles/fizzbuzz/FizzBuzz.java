package examples.puzzles.fizzbuzz;


import java.util.List;

class FizzBuzz {

    private final List<Rule> rules = List.of(
            new Rule(3, "Fizz"),
            new Rule(5, "Buzz")
    );

    void execute() {
        for (int i = 1; i <= 100; i++) {
            var log = numberToString(i);
            System.out.println(log);
        }
    }

    String numberToString(int number) {
        var result = new StringBuilder();
        rules.stream()
                .filter(rule -> rule.applies(number))
                .forEach(rule -> result.append(rule.to()));
        return result.isEmpty()
                ? "" + number
                : result.toString();
    }

    private record Rule(int divisor, String to) {
        boolean applies(int number) {
            return number % divisor == 0;
        }
    }

}
