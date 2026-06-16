package com.sorald;
public class C186540{
public int summation(int[] numbers) {
    return summation(numbers, numbers.length - 1);
}

private int summation(int[] numbers, int till) {
    return (till < 0) ? 0 : numbers[till] + summation(numbers, till - 1);
}

}
