package com.sorald;
public class C195584{
public void doSomething(Object arg){
      Object[] arr=(Object[])arg; // cast the arg into Object[] array
      Object obj=arr[0] ;// will return the object
      String s=(String)arr[1] ;// would return string (add a down-cast to string because that string object when added to array converts to the Object type)
      System.out.println(obj+" "+s);
}

}
