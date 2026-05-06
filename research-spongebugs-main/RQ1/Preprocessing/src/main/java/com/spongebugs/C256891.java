package com.sorald;
public class C256891{
private static String removeO(final char[] str) {
    StringBuffer buff = new StringBuffer();
    for (int index = 0; index < str.length; index++) {
        switch (str[index]) {
        case 'X':
            if (index != 0) {
                int aIndex = index;
                while (aIndex != 0 && str[--aIndex] == 'O') {
                    buff.deleteCharAt(buff.length() - 1);
                }
                buff.append(str[index]);
                aIndex = index;
                while (aIndex != str.length - 1 && str[++aIndex] == 'O') {
                    index++;
                }
            } else if (index != 0) {
                buff.append(str[index]);
            }

            break;
        default:
            buff.append(str[index]);
            break;
        }
    }

    return buff.toString();
}

private static int countO(final char[] str) {
    int count = 0;
    for (final char ch : str) {
        if (ch == 'O') {
            count++;
        }
    }

    return count;
}

public static void main(final String[] args) {
    final char[] str1 = "*OOXOO*OO".toCharArray();

    System.out.println(countO(removeO(str1).toCharArray()));

    final char[] str2 = "*O*OXOO*OO".toCharArray();

    System.out.println(countO(removeO(str2).toCharArray()));
}

}
