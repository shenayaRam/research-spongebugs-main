package com.sorald;
public class CloseableChain implements AutoCloseable {
  private AutoCloseable r1;
  private CloseableChain r2;

  public void attach(AutoCloseable r) {
    if (r1 == null) {
      r1 = r;
    } else {
      if (r2 == null) {
        r2 = new CloseableChain();
      }
      r2.attach(r);
    }
  }

  public void close() throws Exception {
    if (r1 == null) {
      return;
    }
    Throwable t = null;
    try {
      r1.close();
    } catch (Throwable t1) {
      t = t1;
      throw t1;
    } finally {
      if (r2 != null) {
        if (t != null) {
          try {
            r2.close();
          } catch (Throwable t2) {
            t.addSuppressed(t2);
          }
        } else {
          r2.close();
        }
}}}}

