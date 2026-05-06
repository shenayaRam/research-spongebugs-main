package com.sorald;


public class Split {

    public Split(){

        addEm("42.5 7.2 1.2");

    }//constructor 

    private void addEm(String st) {
        int i =0;
        int len = st.length();
        double sum =0 ;

        String s = "";
        st.charAt(0);
        for(int j =0; j< len;j++ ){
            s = s+st.charAt(j);
            if(st.charAt(j)==' ' || j==len-1){
                sum = sum + Double.parseDouble(s);
                s = "";

            } 
        }

        System.out.print(sum);
    }

    public static void main (String args[]){
        new Split();
    }
}

