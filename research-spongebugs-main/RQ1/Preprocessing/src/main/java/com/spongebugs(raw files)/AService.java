package com.sorald;
public class AService {
  private static int init = 0;
  private static class Holder {
    private static final AService theService = new AService(init);
  }

  private AService(int init) {
    System.out.println("AService instance initialized with " + init);
  }

  public static AService instance(int init) {
    AService.init = init;
    return Holder.theService;
  }
}

