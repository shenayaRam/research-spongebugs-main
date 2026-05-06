package com.sorald;
public class C133447{

    private static final String OBJECT_DOES_NOT_REPRESENT_AN_ACUTAL_FUTURE = "Object does not represent an acutal Future";

public boolean cancel(boolean mayInterruptIfRunning)
{
  throw new IllegalStateException(OBJECT_DOES_NOT_REPRESENT_AN_ACUTAL_FUTURE);
}

public boolean isCancelled()
{
  throw new IllegalStateException(OBJECT_DOES_NOT_REPRESENT_AN_ACUTAL_FUTURE);
}

public boolean isDone()
{
  throw new IllegalStateException(OBJECT_DOES_NOT_REPRESENT_AN_ACUTAL_FUTURE);
}

}
