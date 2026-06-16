package com.sorald;
public class C18698{
public static String returnWhatIsInTheArrayAsAString(char[][] array) {
    String string = "";
    for (char[] row : array) {
        string += new String(row) + "\n";
    }
    return string;
}

}
