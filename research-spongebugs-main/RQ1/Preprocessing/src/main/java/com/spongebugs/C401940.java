package com.sorald;
public class C401940{
public void stringMostFrequentCharacter() {
    String str = "My string lekdcd dljklskjffslk akdjfjdkjs skdjlaldkjfl;ak adkj;kfjflakj alkj;ljsfo^wiorufoi$*#&$ *******";
    char[] chars = str.toCharArray(); //optionally - str.toLowerCase().toCharArray();
    int unicodeMaxValue = 65535;    // 4 bytes
    int[] charCodes = new int[unicodeMaxValue];
    for (char c: chars) {
        charCodes[(int)c]++;
    }
    int maxValue = 0;
    int maxIndex = 0;
    for (int i = 0; i < unicodeMaxValue; i++) {
        if (charCodes[i] > maxValue) {
            maxValue = charCodes[i];
            maxIndex = i;
        }
    }
    char maxChar = (char)maxIndex;
    System.out.println("The most frequent character is >" + maxChar + "<  -  # of times: " + maxValue);
}

}
