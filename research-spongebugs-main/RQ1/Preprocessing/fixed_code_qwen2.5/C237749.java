package com.sorald;
import java.util.*;

public class C237749 {
    private static final String venueQuery = 
        "select distinct v from Venue v "
        + "<some joins here> "
        + "WHERE v.venueType = 'VOUCHER_PROVIDER'";
}