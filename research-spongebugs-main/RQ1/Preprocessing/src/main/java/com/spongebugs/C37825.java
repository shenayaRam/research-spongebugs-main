package com.sorald;
public class C37825{
long modPow(long x, long power, long modulo) {
  if (power > 1) {
    x = modPow(x, power / 2, modulo) * modPow(x, (power + 1) / 2, modulo);
  }
  return x - x / modulo * modulo;
}

}
