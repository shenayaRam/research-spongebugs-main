import java.util.*;

class C211189 {
    // Remove this unused "superParam" private field.
    private String superParam;

    public void setSuperParam(String param) {
        if (param == null) {
            throw new IllegalArgumentException("Parameter cannot be null");
        }
        this.superParam = param;
    }

    public String getSuperParam() {
        return superParam;
    }
}