package com.sorald;
    import java.util.Scanner;
    class StdR {

    private static final String GRADE = "Grade: ";

public static void main(String[] args) {
        // TODO Auto-generated method stub

        StdR st = new StdR();
        st.stdR();
        //System.out.println(st.stdR();
    }
        void stdR()
        {
            char[] grade = {'A','B','C','D','E','F'};
            Scanner input = new Scanner(System.in);
            byte[] st = new byte[3];
            double[] percentage = new double[st.length];

            for(byte s = 0; s < st.length; s++){
                System.out.println("\nStudent " + s);
                short noOfMarks = 0;
                short totalMarks = 450;
                percentage[s] = 0.0;
                byte[] marks = new byte[5];

                for (byte i = 0; i < marks.length; i++){

                    System.out.println("Enter marks of Chapter "+ i + ": ");
                    marks[i] = input.nextByte();

                    noOfMarks += marks[i];
                    percentage[s] += (marks[i] * 100) / totalMarks;
                }

                System.out.print("No of marks: " + noOfMarks + "\t");
                System.out.print("Percentage: " + percentage[s] + "\t");
                if (percentage[s] > 79.0 && percentage[s] < 100.1)
                    System.out.print(GRADE + grade[0]);
                else if (percentage[s] > 69.0 && percentage[s] < 80.0)
                    System.out.print(GRADE + grade[1]);
                else if (percentage[s] > 59.0  && percentage[s] < 70.0)
                    System.out.print(GRADE + grade[2]);
                else if (percentage[s] > 49.0 && percentage[s] < 60.0)
                    System.out.print(GRADE + grade[3]);
                else if (percentage[s] > 39.0  && percentage[s] < 50.0)
                    System.out.print(GRADE + grade[4]);
                else if (percentage[s] < 40.0)
                    System.out.print(GRADE + grade[5]);
            }
            double smallest = percentage[0] , largest= percentage[0];

            for (int i=0 ;i< percentage.length; i++) {
                if (percentage[i] < smallest) {
                    smallest = percentage[i];
                } // end finding smallest
                if (percentage[i] > largest) {
                    largest = percentage[i];
                } 

            }
            System.out.println("\n1st Position and Top percentage is " + largest);
            System.out.println("\nLast Position and Least percentage is "+smallest);
        }
    }

