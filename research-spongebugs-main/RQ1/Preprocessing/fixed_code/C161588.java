package com.sorald;

public class C161588 {
    // <end issue>

    public static
    <InputElement, OutputElement extends InputElement,
     InputContainer extends Iterable<InputElement>,
     OutputContainer extends Iterable<OutputElement>>
    OutputContainer checkedCast(InputContainer iterable,
                                Class<OutputElement> clazz) {
        @SuppressWarnings("unchecked")
        OutputContainer output = (OutputContainer) iterable;
        return output;
    }
}