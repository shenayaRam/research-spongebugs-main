package com.sorald;


import java.util.ArrayList;

class Animal {
}

interface Talking {
    void say();
}

class Dog extends Animal implements Talking {
    @Override
    public void say() {
        System.out.println("bau bau");
    }
}

class Cat extends Animal implements Talking {
    @Override
    public void say() {
        System.out.println("miao");
    }
}

class Whatever {
    public static void main(String... args) {
       Dog dog = new Dog();
       Cat cat = new Cat();

       ArrayList<Animal> list = new ArrayList<Animal>();
       list.add(dog);
       list.add(cat);

       for (Animal obj:list) {
          if (obj instanceof Talking) {
              Talking talker = (Talking) obj;
              talker.say();
          }
       }
    }
}

