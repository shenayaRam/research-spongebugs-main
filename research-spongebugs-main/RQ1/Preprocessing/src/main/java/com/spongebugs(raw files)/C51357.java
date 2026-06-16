package com.sorald;
public class C51357{
public enum Faces
{
    JACK( 1, "Jack" ), QUEEN( 2, "Queen" ), KING( 3, "King" ), ACE( 4, "Ace" );

    public int GetNumber()
    {
        return m_number;

    }

    public String GetName()
    {
        return m_name;

    }

    private Faces( int number_, String name_ )
    {
        m_number    = number_;
        m_name      = name_;

    }

    private int     m_number;
    private String  m_name;

}

}
