package com.sorald;
public class C257537{
public enum Constants {
    DB_CF_NAME("agent"),
    DB_CF_ID("agent_id"),
    DB_CF_TEXT("agent_text"),
    DB_CF_LATITUDE("latitude");

    private String name;

    private Constants(String name)
    {
        this.name = name;
    }

    public String getName()
    {
        return name;
    }
}

}
