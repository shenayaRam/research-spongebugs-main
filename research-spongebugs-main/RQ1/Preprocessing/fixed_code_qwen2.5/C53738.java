public class C53738 {
    private int[] data;

    public C53738(int[] a) {
        this.data = new int[a.length];
        System.arraycopy(a, 0, this.data, 0, a.length);
    }

    public static int[] Sort(int[] a[]) {
        for (int i = 1; i < a.length; i++) {
            int term = a[i];
            int j = i - 1;

            while (j >= 0 && term < a[j]) {
                a[j + 1] = a[j];
                j--;
            }

            a[j + 1] = term;
        }
        return a;
    }
}