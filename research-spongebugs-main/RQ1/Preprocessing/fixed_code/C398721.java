// Make C398721 private constructor to hide the implicit public one.
private C398721() {}

public class C398721 {
    // Return XOR of two byte array of different or same size. 
    public static byte[] xor(byte[] data1, byte[] data2) {
        if (data1.length > data2.length) {
            byte[] tmp = data2;
            data2 = data1;
            data1 = tmp;
        }
        for (int i = 0; i < data1.length; i++) {
            data2[i] ^= data1[i];
        }
        return data2;
    }

}