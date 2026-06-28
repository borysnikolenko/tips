package examples.raw;

import java.util.ArrayList;
import java.util.List;

class NumSort {

    List<Long> bubbleSort(List<Long> numbers) {
        var res = new ArrayList<>(numbers);
        var end = res.size() - 1;
        while (end >= 0) {
            for (int i = 0; i < end; i++) {
                long numA = res.get(i);
                long numB = res.get(i + 1);
                var comp = new Comparator(i, numA, numB);
                if (comp.shouldSwap()) {
                    res.set(i, numB);
                    res.set(i + 1, numA);
                }
                System.out.println(res);
            }
            end--;
        }
        return res;
    }

    record Comparator(int index, long a, long b) {
        boolean shouldSwap() {
            System.out.println("Comparing " + a + " with " + b);
            return a > b;
        }
    }

    List<Long> insertionSort(List<Long> numbers) {
        var sorter = new InsertionSorter(new ArrayList<>());
        for (Long number : numbers) {
            sorter = sorter.insert(number);
            System.out.println(sorter);
        }
        return sorter.numbers();
    }

    record InsertionSorter(List<Long> numbers) {
        InsertionSorter insert(Long number) {
            System.out.println("Inserting");
            var newNumbers = new ArrayList<>(numbers);
            if (newNumbers.isEmpty()) {
                newNumbers.add(number);
            } else {
                newNumbers.add(findPlace(number), number);
            }
            return new InsertionSorter(newNumbers);
        }

        int findPlace(long num) {
            var ind = numbers.size();
            for (int i = 0; i < numbers.size(); i++) {
                if (numbers.get(i) > num) {
                    return i;
                }
            }
            return ind;
        }
    }

}

// 0, 2, 1 , 7, 12 , 18, 44

// 1.0 - check if index 2 <= index 3  (4, 7, 3, 2, 11)
//  1.0.1 if yes -> increment index and go to 1.0
//  1.0.2 if no = swap numbers
//    1.0.2.1 check if