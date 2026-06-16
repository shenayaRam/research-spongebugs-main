package com.sorald;
public class C92498{
public static void read_doc_word(final String line){             
    final String[] split = line.split("\t");
    final String doc_id = split[0] ;
    final String word_id = split[1] ;
    System.out.println("doc id " + doc_id ) ;
    System.out.println("word id " + word_id ) ;    
}

}
