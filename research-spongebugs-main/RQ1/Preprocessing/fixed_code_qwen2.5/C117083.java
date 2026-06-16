import java.util.ArrayList;

public class C117083 {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
        list.add("One");
        list.add("Two");
        list.add("Three");
        String s = new String(list);
        // <end issue>
    }
}