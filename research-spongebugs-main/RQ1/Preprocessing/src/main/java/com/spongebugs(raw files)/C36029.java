package com.sorald;
public class C36029{
static String data() {
    int array[] = {1,5,6};
    int alength = array.length;
    //Note extra \n symbol for new line
    String result = "  Location\tData\n";
    for(int i=0;i<alength;i++) {
        result += "  " + i + "\t\t" + array[i] + "\n";
    }
    return result;
}

}
