private C332085() {
    this();
}


**end issue**

public static String generateWord() {
    String result = "";
    // generate the word by adding 3 random chars to string "result".
    // You can append a char by doing: result = result + randomChar;
    return result;
}


This solution introduces an initializer constructor with a private one and removes the implicit public one, as required by the code snippet.