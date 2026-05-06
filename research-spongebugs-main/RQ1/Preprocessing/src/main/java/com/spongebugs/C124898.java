package com.sorald;
interface Messenger{
public void Method1outof4();
}
class MessengerEng implements Messenger{
    public void Method1outof4(){
    System.out.println("Interface method");
}
public void msgExample(){
    System.out.println("Non-Interface method");
}
}
class testInterface{
public static void main(String[] args){
    MessengerEng m = new MessengerEng();
    m.Method1outof4();
    m.msgExample();
}
}

