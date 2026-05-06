package com.sorald;
public class C397115{
void sumArray(int[] A, int[] sum) {
    for (int i = 1; i < sum.length; i++) {
        sum[i] = sum[i - 1] + A[i - 1];
    }
}

int getTotalSum(int[] sum, int start, int last) {
    return sum[last + 1] - sum[start];
}

double minav = Double.MAX_VALUE;
int minind = Integer.MAX_VALUE;

public int solution(int[] A) {
    int[] sum = new int[A.length + 1];
    sumArray(A, sum);
    int startpos = 0;
    for (int i = 1; i <= 2; i++) {
        startpos = 0;
        while (startpos + i < A.length) {
            double suma = getTotalSum(sum, startpos, startpos + i);
            double size = (startpos + i) - startpos + 1;
            double av = suma / size;
            if (av <= minav) {

                if (av < minav || startpos < minind) {
                    minind = startpos;
                }
                minav = av;


            }
            startpos += 1;
        }
    }
    return minind;
}

}
