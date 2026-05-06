package com.sorald;
public class C398186{
double getPrice(int copies){
    return copies>1000 ? 0.25
            : copies>750 ? 0.26
            : copies>500 ? 0.27
            : copies>100 ? 0.28
            : copies>0 ? 0.30
            : 0; // or check this condition first, throwing an exception
}

}
