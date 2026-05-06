package com.sorald;
public class C336384{
static int hcf(int x, int y){
  return (y == 0) ? x : hcf (y, x%y);
}

}
