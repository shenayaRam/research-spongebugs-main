package com.sorald;

import java.util.ArrayList;
import java.util.List;

public class C253733 {
    public String splitPath(String path) {
        if (path == null) { 
            return null;
        }

        if(path.indexOf("/") != -1){
            String subPath = path.substring(path.indexOf("/") + 1);
            splitPath(subPath);
        } 
        return path;
    }
}