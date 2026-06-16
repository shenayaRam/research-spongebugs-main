package com.sorald;
// The following two classes have a default constructor which will be called
// if any descendent doesn't call super(...)

class HasADefaultConstructor {
}

class AlsoHasADefaultConstructor {

    AlsoHasADefaultConstructor() {
    }
}

// But this one doesn't.

class DoesntHaveADefaultConstructor {

    DoesntHaveADefaultConstructor( String a ) {
    }
}

