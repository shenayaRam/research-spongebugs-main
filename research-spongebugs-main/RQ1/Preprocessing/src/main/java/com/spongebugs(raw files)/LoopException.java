package com.sorald;
public class LoopException extends Exception {
    public LoopException(int i, int max) throws LoopException {
        System.out.println( "Loop variable: "+i);
        if (i < max)
          throw new LoopException( i+1, max );
    }
}

