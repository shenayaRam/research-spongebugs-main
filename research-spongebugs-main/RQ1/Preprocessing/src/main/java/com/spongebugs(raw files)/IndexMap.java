package com.sorald;
import java.util.HashMap;

public class IndexMap extends HashMap<Integer, Boolean>
{
  private static final long serialVersionUID = 7891095847767899453L;

  @Override
  public Boolean get(Object key)
  {
    if (containsKey(key))
      return super.get(key);
    return false;
  }
}

