package com.sorald;
public class C236923{
public int sum(int num) {
    return (num == 1) ? 1 : num + sum(num - 1);
}

}
