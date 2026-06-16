package com.sorald;
public class C250324{
String replaced = "Bla bla bla &*( asd asd asd )(* bla bla bla. Yadda yadda yadda &*( akls lkja )(* yadda."
                      .replaceAll("\\Q&*(\\E.+?\\Q)(*\\E", "");

}
