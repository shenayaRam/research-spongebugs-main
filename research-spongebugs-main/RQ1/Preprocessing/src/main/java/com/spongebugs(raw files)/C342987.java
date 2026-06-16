package com.sorald;
public class C342987{
public static void main(final String[] args) {
    final String url =
            "casale-monferrato/incomincia-oggi-roma-l-ultimo-"
                    + "atto-processo-eternit-davanti-corte-cassazione-74506.html";
    final String n = url.substring(url.lastIndexOf('-') + 1, url.lastIndexOf('.'));
    System.out.println(n);
}

}
