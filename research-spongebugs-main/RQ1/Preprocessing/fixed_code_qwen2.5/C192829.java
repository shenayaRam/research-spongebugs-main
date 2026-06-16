package com.sorald;

public class C192829 {
    // <end issue>
    private static String[] splitMessage(String text, int interval) {
        char[] splitText = text.toCharArray();
        String[] message = new String[(int) Math.ceil(((text.length() / (double)interval)))];
        int indexOfSpace = 0, previousIndex = 0, messageCursor = 0, pos = 0;
        for (int i = 0; i < splitText.length-1; ) {
            if (splitText[i] == ' ') {
                indexOfSpace = i;
            } 
            pos++;
            i++;
        if (pos == interval) {
            message[messageCursor] = text.substring(previousIndex, indexOfSpace+1);
            previousIndex = indexOfSpace+1;
            pos=pos-message[messageCursor].length();
            messageCursor++;
        }
        else if(i==splitText.length-1)
        {
            message[messageCursor] = text.substring(previousIndex, text.length());
            break;
        }
    }
    return message;
}

}