package examples.raw;

import org.junit.jupiter.api.Test;

import java.util.List;

class NumSortTest {

    @Test
    void bubbleSort() {
        var res = new NumSort().bubbleSort(List.of(25L, 4L, 7L, 3L, 2L, 11L));
    }

    @Test
    void insertionSort() {
        var res = new NumSort().insertionSort(List.of(25L, 4L, 7L, 3L, 2L, 11L, 1L, 27L, 0L));
    }

}