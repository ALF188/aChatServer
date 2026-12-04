package com.alfindustries.achatserver;

import org.java_websocket.server.WebSocketServer;

import java.io.IOException;
import java.net.InetSocketAddress;

public class Main {
    public static void main(String[] args) throws IOException {
        // Address to bind to
        String bindAddr = System.getProperty("server.host", "localhost");
        // Chat port
        String chatPortStr = System.getProperty("server.chatPort", "8080");
        // Username query port
        String usernamePortStr = System.getProperty("server.usernamePort", "8081");

        int chatPort = Integer.parseInt(chatPortStr);
        int usernamePort = Integer.parseInt(usernamePortStr);

        InetSocketAddress serverAddr = new InetSocketAddress(bindAddr, chatPort);
        InetSocketAddress usernameAddr = new InetSocketAddress(bindAddr, usernamePort);

        WebSocketServer server = new SimpleServer(serverAddr, usernameAddr);
        server.run();
    }
}
