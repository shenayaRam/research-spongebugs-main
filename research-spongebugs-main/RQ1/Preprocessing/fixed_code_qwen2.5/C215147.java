public class C215147 {
    private C215147() {}

    public static int find(int[][] matrix, boolean flag) {
        int ans = 0;

        if (flag) {
            ans = matrix[0][0];
            for (int col = 0; col < matrix.length; col++) {
                for (int row = 0; row < matrix[col].length; row++) {
                    if (ans < matrix[col][row]) {
                        ans = matrix[col][row];
                    }
                }
            }
        } else {
            ans = matrix[0][0];
            for (int col = 0; col < matrix.length; col++) {
                for (int row = 0; row < matrix[col].length; row++) {
                    if (ans > matrix[col][row]) {
                        ans = matrix[col][row];
                    }
                }
            }
        }
        return ans;
    }

}