package com.sorald;
public class ProveIfSorted{

    public static void main( String[] args ){
        int[] myArray = new int[]{ 1, 3, 5, 5, 10, 17, 19 };
        System.out.println( "The array is sorted: " + checkSorted( myArray ) );
    }

    /**
     * This is the public entry point which should be kept as simple as possible.
     * All the caller has is the array, so that is all that should be asked.
     * The public interface should not pass the burden of setup to the caller.
     * Think of this as the wrapper or setup method for the recursive method.
     * 
     * @param array the array under test. Null or empty arrays are considered to
     *               be unsorted -- by definition.
     * @return {@code true} if the array is sorted ascending.
     */
    public static boolean checkSorted( int[] array ){
        // Now we call the recursive method -- if the array is not null. Here we
        // pass in index values and an indicator for what we have found so far.
        // At this point, all we're conserned about is if the array is null or
        // empty.
        return checkSorted( array, 1, array != null && array.length > 0 );
    }

    /**
     * This is the private work horse. Using tail recursion, we can exit if the
     * result of the previous invocation found the array to be unsorted or if we
     * have arrived at the end of the array. Otherwise, we call ourselves with
     * the next index value and the result of the comparison of this entry with
     * the previous entry.
     *
     * @param array the array under test
     * @param ndx    the array slot to examine with the previous slot
     * @param sorted the result of the last examination. As long as this is
     *                {@code true}, we continue testing.
     * @return {@code true} if the array is sorted ascending.
     */
    private static boolean checkSorted( int[] array, int ndx, boolean sorted ){
        if( !sorted || ndx == array.length ){
            return sorted;
        }
        else{
            return checkSorted( array, ndx + 1, array[ ndx - 1] <= array[ ndx] );
        }
    }
}

