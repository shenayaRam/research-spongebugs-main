public class C327675 {

    // Fix the "as this function returns the digits" statement.
    public static void decimalToHex2(int decimal) {
        StringBuilder sb = new StringBuilder();
        while (decimal > 0) {
            char hexValue = returnHex(decimal % 16);
            sb.append(hexValue);
            decimal /= 16;
        }
        String hexString = sb.reverse().toString();
        System.out.print(hexString);
    }

    // Fix the "returnHex" method definition.
    private static char returnHex(int number) {
        switch (number) {
            case 15:
                return 'F';
            case 14:
                return 'E';
            case 13:
                return 'D';
            case 12:
                return 'C';
            case 11:
                return 'B';
            case 10:
                return 'A';
            default:
                return (char) ('0' + number);
        }
    }
}