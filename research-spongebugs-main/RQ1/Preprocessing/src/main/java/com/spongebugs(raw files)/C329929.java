package com.sorald;
public class C329929{
 public static void main(String[] args) {
    int i = 0;
    int j = 7;
    boolean f = true;
    while (i <= 4) {
        switch (--j) {
            case 1:  // no break here
            case 2:
                //  i = f ? i + 7 : i + 1;
                // this you can rewrite to:
                if (f) {
                    i = i + 7;
                } else {
                    i = i + 1;
                }
                break;
            case 3:  // no break here
            case 4:
                // i = !f ? j++ : j--;
                // this you can rewrite to:
                if (!f) {
                    // if f == false
                    i=j; 
                    j++;
                } else {
                    // if f == true
                    i=j;
                    j--;
                }
                break;
            case 5:  // no break here
            case 6:
                //  i = (i == j) ? i - 1 : i + 1;
                // this you can rewrite to:
                if (i == j) {
                    i = i - 1;
                } else {
                    i = i + 1;
                }
        }
    }
    System.out.println("j=" + j + "\ni=" + i);
}

}
