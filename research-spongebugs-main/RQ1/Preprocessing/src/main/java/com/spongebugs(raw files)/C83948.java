package com.sorald;
public class C83948{
public static void count(char[] grade,int []count)//changed
{

int numofa = 0, numofb = 0, numofc = 0, numofd = 0, numoff = 0;

for (int i = 0; i < grade.length; i++){
    if (grade[i] == 'A'){
        numofa++;
    }else if (grade[i] == 'B'){
    numofb++;
    }else if (grade[i] == 'C'){
        numofc++;
    }else if (grade[i] == 'D'){
        numofd++;
    }else if (grade[i] == 'F'){
        numoff++;
    }   

}

//changed
count[0]=numofa;
count[1]=numofb;
count[2]=numofc;
count[3]=numofd;
count[4]=numoff;
} 

}
