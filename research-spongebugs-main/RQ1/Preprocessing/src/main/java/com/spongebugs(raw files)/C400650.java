package com.sorald;
public class C400650{
public static final String WEBSOCKETHOST = "localhost";         // TODO: Get from configuration
public static final int WEBSOCKETPORT = 10080;                  // TODO: Get from configuration
public static final String WEBSOCKETSERVERROOT = "/sceagents";  // TODO: Get from configuration
public static final String WEBSOCKETSERVERENDPOINT = "neo";     // TODO: Get from configuration
public static final String WEBSOCKETPROTOCOL = "ws";            // TODO: Get from configuration

String uri = WEBSOCKETPROTOCOL + "://" + WEBSOCKETHOST + ":" + Integer.toString(WEBSOCKETPORT) + WEBSOCKETSERVERROOT + "/" + WEBSOCKETSERVERENDPOINT;

}
