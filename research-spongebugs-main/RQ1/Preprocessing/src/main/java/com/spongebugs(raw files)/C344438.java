package com.sorald;
public class C344438{
String s = decode(9,
        "Xwuh cqn vnmrxlan jan jufjhb jc cqnra knbc\n" +
        "Cqn zdrlt kaxfw oxg sdvynm xena cqn ujih mxp\n" +
        "Anjurch rb cqn vdamna xo j knjdcrodu cqnxah kh j pjwp xo dpuh ojlcb\n" +
        "Fqx hxd pxwwj cx ljuu, pqxbckdbcnab\n" +
        "Cx naa rb qdvjw, kdc cx anjuuh oxdu cqrwpb dy anzdranb j lxvydcna\n" +
        "Cx kn xa Wxc cx kn cqjc rb cqn zdnbcrxw\n" +
        "Adunb jan vjmn oxa cqn pdrmjwln xo frbn vnw jwm cqn xknmrnwln xo oxxub\n" +
        "Hxd ljw wnena dwmnanbcrvjcn cqn bcdyrmrch xo cqn pnwnaju ydkurl\n" +
        "Cqxbn fqx frbq cx jyynja frbn jvxwp oxxub, jvxwp cqn frbn bnnv oxxurbq\n");

String decode(int key, String text) {
    char[] chars = text.toCharArray();
    for (int i = 0; i < chars.length; ++i) {
        char ch = chars[i];
        if ('a' <= ch && ch <= 'z') {
            ch = (char) ('a' + (((int)ch - 'a' + 26 - key) % 26));
        } else if ('A' <= ch && ch <= 'Z') {
            ch = (char) ('A' + (((int)ch - 'A' + 26 - key) % 26));
        }
        chars[i] = ch;
    }
    return new String(chars);
}

}
