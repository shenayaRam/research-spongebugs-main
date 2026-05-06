package com.sorald;
public class C197230{
public static String do_conversion (String str)
{
char c;
StringBuilder output = new StringBuilder("{");

for(int i = 0; i < str.length(); i++)
{
c = str.charAt(i);

if(c=='e')
output.append("{mathrm{e}}");

else if(c=='(')
output.append('{');

else if(c==')')
output.append('}');

else if(c=='+')
output.append("{cplus}");

else if(c=='-')
output.append("{cminus}");

else if(c=='*')
output.append("{cdot}");

else if(c=='/')
output.append("{cdivide}");

else output.append(c); // else copy the character normally
}

output.append(", mathrm{d}x}");
return output.toString();
}

}
