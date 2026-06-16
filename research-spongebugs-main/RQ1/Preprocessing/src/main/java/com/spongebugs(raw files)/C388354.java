package com.sorald;
public class C388354{
void matrixExecute(MatrixExecutor executor) {
    for (int row = 0; row < 8; row++) {
        for (int col = 0; col < 8; col++) {
            executor.execute(col, row);
        }
    }
}
private interface MatrixExecutor {
    void execute(int col, int row);
}

}
