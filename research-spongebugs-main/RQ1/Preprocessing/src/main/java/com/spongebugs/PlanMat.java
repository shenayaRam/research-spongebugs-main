package com.sorald;
  public class PlanMat
    {
    public int i[];
            public int eos[];    
            public double rho0[]; 
            public double c[];
            public double nn[];
            public double[] Ks0;
            public double[] Ksp;

            public void assign(){
                i = new int [ 51 ];
                eos = new int [ 51 ];
                rho0 = new double [ 51 ];
                c = new double [ 51 ];
                nn = new double [ 51 ];
                Ks0 = new double [ 51 ];
                Ksp =new double [ 51 ];
            }
            public void add(){
                i[0] = 0;
                eos [ 0 ] = 0;
                rho0 [ 0 ] = 0;
                c [ 0 ] = 0;
                nn [ 0 ] = 0;
                Ks0 [ 0 ] = 0;
                Ksp [ 0 ] = 0;
            }
    }

