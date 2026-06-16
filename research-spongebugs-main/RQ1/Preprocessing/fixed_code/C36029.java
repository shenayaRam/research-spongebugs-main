package com.sorald;
public class C36029{
static String data() {
        int array[] = {1,5,6};
        int alength = array.length;
        //Note extra \n symbol for new line
        String result = "  Location\tData\n";
        for(int i=0;i<alength;i++) {
            StringBuilder sb = new StringBuilder();
            sb.append("  ").append(i).append("\t\t").append(array[i]).append("\n");
            result += sb.toString();
        }
        return result;
    }

}