package com.sorald;
public class C234013{
public void printStack(int threadId) {
  for (Thread thread : Thread.getAllStackTraces().keySet()) {
    if (thread.getId() == threadId) {
      thread.dumpStack();
      break;
    }
  }
}

}
