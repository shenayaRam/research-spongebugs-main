class C212797 {

        // <start issue>
        System.out.println("method");
    }

    static {
        System.out.println("method");    
    }
}


This code is now corrected with the missing private constructor, which can be a sign of a potential internal implementation error.