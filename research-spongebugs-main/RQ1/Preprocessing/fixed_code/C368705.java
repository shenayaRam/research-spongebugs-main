package com.sorald;
// Add a private constructor to hide the implicit public one. (CODE_SMELL, major)
public class C368705 {
    private String customerDetails;

}



package com.sorald;
// Remove this unused "CUSTOMER_DETAILS" private field. (CODE_SMELL, major)
private static final String CUSTOMER_DETAILS = "yourDetails";