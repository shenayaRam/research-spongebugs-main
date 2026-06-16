package com.sorald;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.text.MessageFormat;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

public class SVGMap {
    private static String prefix = "";
    private static String postfix = "";
    private static Map<String, String> worldMap = new TreeMap<String, String>();

    private final static String pathFormat = "<path id=\"{0}\" d=\"{1}\" fill=\"{2}\" />"; 
    static {

        try {
            List<String> lines = Files.readAllLines(FileSystems.getDefault().getPath("world.svg"), StandardCharsets.UTF_8);

            boolean pathstarted = false;
            for(String line : lines) {
                if(isPath(line)) {
                    pathstarted = true;
                    worldMap.put(getCountry(line), getPath(line));
                } else {
                    if(!pathstarted) {
                        prefix += line;
                    }
                    else {
                        postfix += line;
                    }

                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    /**
     * @param args
     * @throws IOException 
     */
    public static void main(String[] args) throws IOException {
        Set<String> countries = new TreeSet<String>();
        for(String country : args) {
            countries.add(country);
        }
        FileOutputStream fileOutputStream = new FileOutputStream("out.svg");
        OutputStreamWriter out = new OutputStreamWriter(fileOutputStream, StandardCharsets.UTF_8);

        out.append(prefix);
        Set<String> countrySet = new TreeSet<>(countries); // Use the correct method to get unique countries
        for(String country : countrySet) {
            out.append(MessageFormat.format(pathFormat, country, worldMap.get(country), countrySet.contains(country) ? "tomato" : "grey"));
        }
        out.append(postfix);
        out.flush();
        out.close();
    }

    private static String getPath(String line) {
        String part = line.split("=")[2];
        String path = part.split("\"")[1];
        return path;
    }

    private static String getCountry(String line) {
        String part = line.split("=")[1];
        String country = part.split("\"")[1];
        return country;
    }

    private static boolean isPath(String line) {
        return line.startsWith("<path");
    }
}