package com.sorald;
public class C401923{
public void generateParantheses(int n){
    helper(n,0,0,"");
}
public void helper(int n, int open, int close, String result){

    if(result.length()==2*n) { 
    // easy enough to understand? one open and one close for each n?
        System.out.println(result);
        return;
    }
    if(open<n){
        //start off with all n open parantheses
        helper(n, open+1, close, result+"(" );
    }
    if(close<open){
        // now check if we can add closing parantheses on top of open in this condition
        helper(n, open, close+1, result+")");
    }
}

}
