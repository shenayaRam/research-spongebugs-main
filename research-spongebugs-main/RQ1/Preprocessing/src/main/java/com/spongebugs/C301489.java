package com.sorald;
public class C301489{
public static void main(String[] args) {
    String test ="\\ipAddress\\FolderA\\InnerFolderA\\abc.mp4";

    String parts[] = test.split("\\\\");
            String part0 = parts[0];
            String part1 = parts[1];
            String part2 = parts[2];
            System.out.println(part1);
}

}
