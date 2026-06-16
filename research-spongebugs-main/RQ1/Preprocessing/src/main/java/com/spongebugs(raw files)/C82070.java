package com.sorald;
class SumClass {
    public int sum100() {
        int sum = 0;
        for (int count = 1; count <= 100; count++)
            sum += count;
        return sum;
    }
    public static void main(String[] args) {
        SumClass obj = new SumClass();
        System.out.println("Sum->" + obj.sum100());

    }


}

