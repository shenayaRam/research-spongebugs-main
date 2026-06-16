<code>
package com.sorald;
public class C92496{
    private String doc_id;
    private String word_id;

    public C92496(String doc_id, String word_id) {
        this.doc_id = doc_id;
        this.word_id = word_id;
    }

    public static void read_doc_word(String line) {       
        String[] tokens = line.split("\\s+");
        System.out.println("Doc ID:" + tokens[0]);
        System.out.println("Word ID:" + tokens[1]);
    }
}
</code>