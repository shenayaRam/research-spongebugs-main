package com.sorald;
public class C196910{
   public static void main (String[] args) throws java.lang.Exception
    {
        // Three test cases...
        String pieces[] = SplitString("Example-for-my-Question", 3);
        //String pieces[] = SplitString("Ex", 3);
        //String pieces[] = SplitString(null, 3);

        if (null != pieces)
        {
            for (int i = 0; i < pieces.length; i++)
            {
                System.out.println(pieces[i]);
            }
        }
    }

    private static String[] SplitString(String source, int size)
    {
        String result[] = null;

        if (null != source && source.length() > size)
        {
            int numberOfElements = source.length() / size;
            int modulo = source.length() % size;
            if (modulo > 0)
            {
                numberOfElements++;
            }

            result = new String[numberOfElements];

            for (int i = 0; i < numberOfElements; i++)
            {
                if (numberOfElements - 1 != i)
                {
                    result[i] = source.substring(i * size, (i * size) + size);
                }
                else
                {               
                    result[numberOfElements - 1] = source.substring(i * size, (i * size) + modulo);
                }
            }
        }
        else if (null != source)
        {
            result = new String[1];
            result[0] = source;
        }

        return result;
    }

}
