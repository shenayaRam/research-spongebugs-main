package com.sorald;

class NumberOfInvocations {
    private int i = 0;
}



package com.sorald;

import java.util.List;

public class NumberOfInvocations {
    public static void main(String[] args) {
        List<String> numberOfInvocationsList = new ArrayList<>();
        numberOfInvocationsList.add("Incrementing the counter...");
        
        for (int i = 0; i < numberOfInvocationsList.size(); i++) {
            System.out.println(numberOfInvocationsList.get(i));
        }
    }
}