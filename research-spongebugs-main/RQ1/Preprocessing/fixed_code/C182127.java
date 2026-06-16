public class C182127 {
    public boolean startHi(String str) {
        // Move the "hi" string literal on the left side of this string comparison.
        if (str.length() < 2) return false;
        
        String firstTwo = str.substring(0, 2);
        
        // Check if the substring is "hi"
        if (firstTwo.equals("hi")) {
            return true;
        } else {
            return false;
        }
    }
}