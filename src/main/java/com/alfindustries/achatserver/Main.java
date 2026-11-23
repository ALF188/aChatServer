package com.alfindustries.achatserver;

import org.java_websocket.server.WebSocketServer;

import java.io.IOException;
import java.net.InetSocketAddress;

import static com.alfindustries.achatserver.Constants.Server.*;

public class Main {
    public static void main(String[] args) throws IOException {
        WebSocketServer server = new SimpleServer(new InetSocketAddress(SERVER_ADDR, CHAT_PORT));
        server.run();
    }
}
