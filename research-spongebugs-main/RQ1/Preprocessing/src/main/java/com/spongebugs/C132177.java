package com.sorald;
import javax.script.*;

interface GraphFunction {
    double eval(double x);

    public static GraphFunction createFromString(String expression) {
        try {
            ScriptEngine engine = new ScriptEngineManager()
                .getEngineByName("JavaScript");
            engine.eval("function graphFunc(x) { return " + expression + "; }");
            final Invocable inv = (Invocable)engine;
            return new GraphFunction() {
                @Override
                public double eval(double x) {
                    try {
                        return (double)inv.invokeFunction("graphFunc", x);
                    } catch (NoSuchMethodException | ScriptException e) {
                        throw new RuntimeException(e);
                    }
                }
            };
        } catch (ScriptException e) {
            throw new RuntimeException(e);
        }
    }
}

