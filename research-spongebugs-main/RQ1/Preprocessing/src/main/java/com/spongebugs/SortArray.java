    package com.sorald;


    public class SortArray {

        public static void main(String[] args) {

            double [] studentsGPA = {8.3,7.2,10,6.5,4.9};
            int count = studentsGPA.length;
            int i, j; // used to index into the array
            double temp;

            for (i = 1; i < count ; ++i) {
                j = i;
                while (j > 0 && (temp = studentsGPA[j]) < studentsGPA[--j]) {   // can use students[j].getGPA() similarly 
                    studentsGPA[j+1] = studentsGPA[j];
                    studentsGPA[j] = temp;
                }
            }

            for (double sgpa : studentsGPA ) {
                System.out.println(sgpa);
            }
        }

    }

