package com.sorald;
public class C18698{
public static String returnWhatIsInTheArrayAsAString(char[][] array) {
    StringBuilder string = new StringBuilder("");
    for (char[] row : array) {
        string.append(new String(row) + "\n");
    }
    return string.toString();
}

}
