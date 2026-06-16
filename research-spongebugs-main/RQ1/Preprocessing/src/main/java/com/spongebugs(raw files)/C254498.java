package com.sorald;
public class C254498{
int ip2Num(final String ip) {
    int result = 0;
    final String[] segs = ip.split("\\.");
    int c = 32;
    for (final String s : segs) {
        result |= Integer.parseInt(s) << c;
        c -= 8;
    }
    return result;
}
// not used at that moment
String long2Ip(final int l) {
    String result = "" + l;
    result = result.replaceAll("(?<=\\d{3})(\\d{3})", ".$1");
    return result;
}
void sendIfMatch(final String ip, final String netmask) {
    final int lIp = ip2Num(ip);
    final int lNm = ip2Num(netmask);
    final boolean matches = ((lIp & lNm) == lIp);
    if (matches) {
        System.out.println("we should do something for ip " + ip);
    } else {
        System.out.println("dont match: " + lIp + "::" + lNm);
    }
}
void test() {
    sendIfMatch("10.2.22.1", "10.2.22.255");
}

}
