package com.sorald;
    class IO 
    {
        static void m() throws Exception
        {
            try
            {   //2
                throw new Exception();
            } finally{
                    //3
                System.out.println("finally");
            }
        }
        public static void main(String [] args) 
        {
            try {
                m();//1 method called
            } catch (Exception ex) {
                  //4 the control returns
                 System.out.println("catch");
            }
                //5
            System.out.println("finish");
        }
    }

