package com.sorald;
public class C331881{
String result =
    "My Name Is".chars()
                .filter(c -> c > 64 && c < 97)
                .collect(StringBuilder::new,
                         (sb, c) -> sb.append((char) c),
                         (sb1, sb2) -> sb1.append(sb2.toString()))
                .toString();

}
