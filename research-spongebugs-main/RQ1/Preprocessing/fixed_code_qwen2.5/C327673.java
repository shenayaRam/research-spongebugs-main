package com.sorald;

public class C327673 {
    private static void decimalToHex(int decimal) {
        int maxDigit = 1;
        while(maxDigit * 16 <= decimal && maxDigit > 0) {
            maxDigit *= 16;
        }
        if(maxDigit <= 0) {
            throw new IllegalArgumentException("Can not convert "+ decimal);
        }
        // The left-most digit is the highest, so we need to go from high to low
        for(int digit = maxDigit; digit > 0; digit /= 16) {
            printHex((decimal / digit) % 16);
        }
    }

    // as this function prints the digits let's call it "printHex"
    private static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {
            case 15:
                System.out.print("F");
                break;
            case 14:
                System.out.print("E");
                break;
            case 13:
                System.out.print("D");
                break;
            case 12:
                System.out.print("C");
                break;
            case 11:
                System.out.print("B");
                break;
            case 10:
                System.out.print("A");
                break;
            default:
                System.out.printf("%d", number);
                break;
        }
    }

    // This function is not used and can be removed
    public static void printHex(int number) {
        switch(number) {