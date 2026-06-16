package com.sorald;
public class C384525{
public static void zeroDistance(int a[]){
    for(int x=0;x<a.length;x++){
        if(a[x]!=0){
            int leftdist=recurse(-1,a,0,x);
            int rightdist=recurse(1,a,0,x);
            int bestdist;
            if(leftdist<0||rightdist<0)
                bestdist=Math.max(leftdist,rightdist);//one (or (hopefully not) both of them) is negative(nothing awaits thou)
            else
                bestdist=Math.min(leftdist,rightdist);//both are positive, get the better one
            a[x]=bestdist;
        }
    }
}
public static int recurse(int dir,int a[],int count,int index){
    if(a[index]==0)//if we found a zero give back the count
        return count;
    if(index==0||index==a.length-1)//if we reached the end without getting a zero give negative one
        return -1;
    return recurse(dir,a,count+1,index+dir);//keep going

}

}
