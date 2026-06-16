package com.sorald;
public class VarHolder {

    private Object[] vars;

    public VarHolder(Object... vars)
    {
        this.vars = vars;
    }

    /**
     * Gets vars.
     * @return vars
     */
    public Object[] getVars()
    {
        return vars;
    }


}

