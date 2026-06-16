package com.sorald;
    import java.util.Enumeration;
    import java.util.Vector;

    public class Modification_On_Eumeration {
        public static void main(String[] args) {
            Vector<Integer> vector = new Vector<Integer>();
            vector.add(1);
            vector.add(2);
            System.out.println("After adding 1 and 2 to the Vector<Integer>");
            System.out.println(vector);//here it is printing 12(ok)
            Enumeration<Integer> enumeration = vector.elements();
            while (enumeration.hasMoreElements()) {
                Integer integer = (Integer) enumeration.nextElement();
                System.out.println("in first loop before print");
                System.out.println(integer);//why it is printing 123 instead of 12(reason ????)
                System.out.println("in first loop after print");
            }
            vector.add(3);
            while (enumeration.hasMoreElements()) {
                Integer integer1 = (Integer) enumeration.nextElement();
                System.out.println(integer1);//why it is not printing ???
                System.out.println("why not printing");
            }
        }
    }

