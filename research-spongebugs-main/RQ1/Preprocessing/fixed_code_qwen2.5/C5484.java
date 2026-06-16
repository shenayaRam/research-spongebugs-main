private C5484() {
    throw new AssertionError("C5484 cannot be instantiated");
}

public static long hashFor(String s) {
   long h = 0;
   for(int i = 0; i < s.length(); i++)
       h = h * 10191 + s.charAt(i);
   return h;
}