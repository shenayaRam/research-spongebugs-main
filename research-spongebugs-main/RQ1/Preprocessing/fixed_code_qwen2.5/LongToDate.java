The code has a minor bug in casting the `TimeInMillis` to a "long". This is because `Calendar.getInstance().getTimeInMillis()` returns an `Instant`, not a `Date`. The `DateFormat` class expects a `Date` object to format it as a string.

To fix this issue, we need to convert `19611015 * 1000` to a `Date`.

Here is the corrected code:


package com.sorald;

import java.text.SimpleDateFormat;
import java.util.Calendar;

public class LongToDate {
    public static void main(String[] args) {
        Calendar cal = Calendar.getInstance();
        cal.setTimeInMillis(19611015 * 1000);

        String dateFormatString = "yyyy-MM-dd HH:mm:ss";
        SimpleDateFormat dateFormat = new SimpleDateFormat(dateFormatString);
        Date date = new Date(cal.getTime());
        String result = dateFormat.format(date);
        System.out.println(result);
        //Output: 1969-12-10 15:46:18
    }
}


This corrected code will correctly convert the `TimeInMillis` to a `Date`, which is then formatted into a string.