package com.sorald;
public class C243708{
String s1 = "java";
String s2 = "ja" + "va";
// <i>"ja" appends to "va".</i> As the compiler optimization pass realizes
// that <i>"ja" + "va"</i> is <i>literal "java"</i>, it burns down the two strings into
// <b>the same literal as s1.</b>

String s3 = "ja";
String s4 = s3 + "va";
// <i>s3 appends to "va".</i> As the compiler cannot effectively study the literal,
// <b>It is allowed to be concatenated at run-time.</b> This allows <i>"java"</i> to be
// created from the heap, instead of from the common pool.
}
