package com.sorald;
public class C308518{
public static void main(String[] args) throws Exception {
    String firstName = "Stack";
    String lastName = "Overflow";
    System.out.println(printName(firstName, lastName));
}

private static String printName(String firstName, String lastName) {
    StringBuilder buffer = new StringBuilder();
    String cleanFirstName = avoidNull(firstName, "");
    String cleanLastName = avoidNull(lastName, "");
    if (!cleanLastName.isEmpty()) {
        buffer.append(cleanLastName);
    }
    if (!cleanFirstName.isEmpty()) {
        if (!cleanLastName.isEmpty()) {
            buffer.append(", ");
        }
        buffer.append(cleanFirstName);
    }
    return buffer.toString();
}

private static String avoidNull(String str, String alternate) {
    if (str == null || str.isEmpty()) {
        return alternate;
    }
    return str;
}

}
