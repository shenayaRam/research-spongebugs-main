package com.sorald;

import java.util.Abstract;

public abstract class Abstract
{
    abstract public Abstract make();
}

public class ConcreteA extends Abstract
{
    @Override
    public ConcreteA make()
    {
        return new ConcreteA();
    }

    public static void main(String[] args)
    {
        ConcreteA a0 = new ConcreteA(); // <start issue>
        ConcreteA ma0 = a0.make(); // <end issue>

        ConcreteB b0 = new ConcreteB(); // <start issue>
        ConcreteB mb0 = b0.make(); // <end issue>

        // This is possible, but you'd like to not allow this
        static class ConcreteC extends Abstract
        {
            @Override
            public ConcreteA make()
            {
                return new ConcreteA();
            }
        }

        System.out.println(a0.make());
    }
}