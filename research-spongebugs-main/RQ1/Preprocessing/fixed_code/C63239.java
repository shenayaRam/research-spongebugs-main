package com.sorald;

import java.util.ArrayList;

public class C63239 {
    private ArrayList<String> mItems; // Use List instead of Array for better performance

    public void addItem(String item) {
        if (mItems == null) {
            mItems = new ArrayList<>();
        }
        mItems.add(item);
    }

    public String getLastClickedItem() {
        return mItems.get(mItems.size() - 1);
    }
}