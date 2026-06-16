public class C391826{

    private C391826(){} // Hide the implicit public one

    public static long gcd(long first, long second) {
        long big = 0;
        long small = 0;

        if(first > second) {
            big=first;
            small=second;
        }
        else {
            big=second;
            small=first;
        }

        long temp = big % small;
        while( (temp) > 1 ) {
            big = small;
            small = temp;
            temp = big % small;
        }

        if( temp == 0 ) {
            return small ;
        }
        else if( temp == 1) {
            return 1;
        }
        else {
            return -1; // will never occur. hack for compilation error.
        }
    }
}