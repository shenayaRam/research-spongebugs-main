package com.sorald;


public class Parseromatic {

    private static final String TOP_DOMAIN_N_A = "Top-Domain: N/A";
    private static final String SUBDOMAIN_N_A = "Subdomain: N/A";
    private static final String PORT_N_A = "Port: N/A";
    private static final String DOMAIN = "Domain: ";
    private static final String PORT = "Port: ";
    private static final String SUBDOMAIN = "Subdomain: ";
    private static final String TOP_DOMAIN = "Top-Domain: ";


    public static void main(String[] args) {

        Parseromatic parser = new Parseromatic();
        parser.extract("http://www.google.com/");
        parser.extract("ftp://www.google.com");
        parser.extract("http://google.com/");
        parser.extract("google.com");
        parser.extract("localhost:80");

    }

    public void extract(String a){

        if(a.contains(".")){ // Initial outOfBounds proof check in cases like (http://localhost:80)
            String leadingString = a.substring(0, a.indexOf(".")); // First portion of the URL

            boolean hasProto = protocol(leadingString);

            // Now lets grab the rest
            String trailingString = a.substring(a.indexOf(".")+1, a.length());

            // Check if it contains a forward-slash
            if(trailingString.contains("/")){

                // We snip out everything before the slash

                String middleString = snipOffPages(trailingString);

                // Now we're only left with the domain related things

                // Check if subdomain was left in the leadingString

                if(middleString.contains(".")){
                    // Yep so lets deal with that

                    if(hasProto){ // If it had a protocol
                        System.out.println(SUBDOMAIN+leadingString.substring(leadingString.indexOf("://")+3, leadingString.length()));
                    } else { // If it didn't have a protocol
                        System.out.println(SUBDOMAIN+leadingString);
                    }

                    // Now let's split up the rest

                    String[] split1 = middleString.split("\\.");

                    System.out.println(DOMAIN+split1[0]);

                    // Check for port
                    if (split1[1].contains(":")){

                        // Assuming port is specified

                        String[] split2 = split1[1].split(":");

                        System.out.println(TOP_DOMAIN+split2[0]);

                        System.out.println(PORT+split2[1]);

                    } else {

                        // Assuming no port specified

                        System.out.println(TOP_DOMAIN+split1[1]);

                        System.out.println(PORT_N_A);
                    }


                } else {

                    // No subdomain was present

                    System.out.println(SUBDOMAIN_N_A);

                    if(hasProto){ // If it had a protocol
                        System.out.println(DOMAIN+leadingString.substring(leadingString.indexOf("://")+3, leadingString.length()));
                    } else { // If it didn't have a protocol
                        System.out.println(DOMAIN+leadingString);
                    }

                    // Check for port
                    if (middleString.contains(":")){

                        // Assuming port is specified

                        String[] split2 = middleString.split(":");

                        System.out.println(TOP_DOMAIN+split2[0]);

                        System.out.println(PORT+split2[1]);

                    } else {

                        // Assuming no port specified

                        System.out.println(TOP_DOMAIN+middleString);

                        System.out.println(PORT_N_A);
                    }

                }


            } else { // We assume it only contains domain related things

                if(trailingString.contains(".")){
                    // Yep so lets deal with that

                    if(hasProto){ // If it had a protocol
                        System.out.println(SUBDOMAIN+leadingString.substring(leadingString.indexOf("://")+3, leadingString.length()));
                    } else { // If it didn't have a protocol
                        System.out.println(SUBDOMAIN+leadingString);
                    }

                    // Now let's split up the rest

                    String[] split1 = trailingString.split("\\.");

                    System.out.println(DOMAIN+split1[0]);

                    // Check for port
                    if (split1[1].contains(":")){

                        // Assuming port is specified

                        String[] split2 = split1[1].split(":");

                        System.out.println(TOP_DOMAIN+split2[0]);

                        System.out.println(PORT+split2[1]);

                    } else {

                        // Assuming no port specified

                        System.out.println(TOP_DOMAIN+split1[1]);

                        System.out.println(PORT_N_A);
                    }


                } else {

                    // No subdomain was present

                    System.out.println(SUBDOMAIN_N_A);

                    if(hasProto){ // If it had a protocol
                        System.out.println(DOMAIN+leadingString.substring(leadingString.indexOf("://")+3, leadingString.length()));
                    } else { // If it didn't have a protocol
                        System.out.println(DOMAIN+leadingString);
                    }

                    // Check for port
                    if (trailingString.contains(":")){

                        // Assuming port is specified

                        String[] split2 = trailingString.split(":");

                        System.out.println(TOP_DOMAIN+split2[0]);

                        System.out.println(PORT+split2[1]);

                    } else {

                        // Assuming no port specified

                        System.out.println(TOP_DOMAIN+trailingString);

                        System.out.println(PORT_N_A);
                    }

                }

            }

        } else {

            // Assuming only one level exists

            boolean hasProto = protocol(a);

            // Check if protocol was present
            if(hasProto){
                String noProto = a.substring(a.indexOf("://")+3, a.length());

                // If some pages or something is specified
                if(noProto.contains("/")){
                    noProto = snipOffPages(noProto);
                }

                // Check for port
                if(noProto.contains(":")){

                    String[] split1 = noProto.split(":");

                    System.out.println(SUBDOMAIN_N_A);
                    System.out.println(DOMAIN+split1[0]);
                    System.out.println(TOP_DOMAIN_N_A);
                    System.out.println(PORT+split1[1]);

                } else {

                    System.out.println(SUBDOMAIN_N_A);
                    System.out.println(DOMAIN+noProto);
                    System.out.println(TOP_DOMAIN_N_A);
                    System.out.println(PORT_N_A);

                }

            } else {

                // If some pages or something is specified
                if(a.contains("/")){
                    a = snipOffPages(a);
                }

                // Check for port
                if(a.contains(":")){

                    String[] split1 = a.split(":");

                    System.out.println(SUBDOMAIN_N_A);
                    System.out.println(DOMAIN+split1[0]);
                    System.out.println(TOP_DOMAIN_N_A);
                    System.out.println(PORT+split1[1]);

                } else {

                    System.out.println(SUBDOMAIN_N_A);
                    System.out.println(DOMAIN+a);
                    System.out.println(TOP_DOMAIN_N_A);
                    System.out.println(PORT_N_A);

                }

            }



        }

        System.out.println(); // Cosmetic empty line, can ignore


    }

    public String snipOffPages(String a){
        return a.substring(0,a.indexOf("/"));
    }

    public boolean protocol(String a) {
        // Protocol extraction
        if(a.contains("://")){ // Check for existance of protocol declaration
            String protocolString = a.substring(0, a.indexOf("://"));
            System.out.println("Protocol: "+protocolString);
            return true;
        }
        else {
            System.out.println("Protocol: N/A");
            return false;
        }
    }

}

