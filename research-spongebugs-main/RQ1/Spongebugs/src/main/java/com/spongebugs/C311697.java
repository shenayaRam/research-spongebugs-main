package com.sorald;
public class C311697{
private boolean compare(String property, String operator, String operand) {
    int pv = Integer.parseInt(property);
    int ov = Integer.parseInt(operand);
    if ("<".equals(operator)) {
        return pv < ov;
    } else if ("<=".equals(operator)) {
        return pv <= ov;
    } else if (">".equals(operator)) {
        return pv > ov;
    } else if (">=".equals(operator)) {
        return pv >= ov;
    } else if ("!=".equals(operator)) {
        return pv != ov;
    } else if ("=".equals(operator) || "==".equals(operator)) {
        return pv == ov;
    }
    return false;
}

}
