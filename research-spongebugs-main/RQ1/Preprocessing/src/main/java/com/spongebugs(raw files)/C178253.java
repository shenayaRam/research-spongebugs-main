package com.sorald;
public class C178253{
public static enum ExampleEnum
{
    A{
        @Override
        public Integer returnA ()
        {
            return 42;
        }
    },
    B{
        @Override
        public String returnB ()
        {
            return "Foo";
        }
    }
    ;
    public Integer returnA ()
    {
        return null;
    }
    public String returnB ()
    {
        return null;
    }
}

}
