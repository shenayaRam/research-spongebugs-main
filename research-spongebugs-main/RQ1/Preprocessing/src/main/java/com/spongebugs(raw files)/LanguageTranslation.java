package com.sorald;


import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

import javax.swing.JLabel;

public class LanguageTranslation {

public JLabel test;

public LanguageTranslation() {
    test = new JLabel();
    test.setText("Original");
}

public static void main(String[] args) {
    LanguageTranslation obj = new LanguageTranslation();
    System.out.println(obj.test.getText());

    Class clazz = LanguageTranslation.class;
    Field[] fields = clazz.getFields();
    for (Field f : fields) {
        try {
            Class typ = f.getType();
            System.out.println("Type is:" + f.getType() + "\t Name:" + f.getName());
            if (typ.equals(JLabel.class)) {
                System.out.println(f);
                try {
                    Method m = typ.getMethod("setText", String.class);
                    System.out.println(m);
                    m.invoke(obj.test, "Changed Value");
                } catch (NoSuchMethodException | IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
                    e.printStackTrace();
                }
            }
            System.out.println(obj.test.getText());
        } catch (SecurityException e) {
            e.printStackTrace();
        }
    }
  }
}

