package com.sorald;
public class C15352{
public static void main(String[] args) {
  String pattern = "[0-9]+\n[0-9][0-9]:[0-9][0-9]:[0-9][0-9],[0-9][0-9][0-9] "
      + "--> [0-9][0-9]:[0-9][0-9]:[0-9][0-9],[0-9][0-9][0-9]\n";
  String in = "And we're never gonna\n"
      + "bust out of our cocoons\n\n65\n"
      + "00:03:04,113 --> 00:03:06,815\n"
      + "- if we don't put our busts out there.\n"
      + "- Nice metaphor.\n\n66\n"
      + "00:03:06,833 --> 00:03:09,418\n"
      + "And we can just go to\n"
      + "the piano bar and not sing";
  in = in.replaceAll(pattern, "\n").replace("\n\n",
      "\n");
  System.out.println(in);
}

}
