package com.alfindustries.achatserver.util.Library;

import com.alfindustries.achatserver.util.Library.util.HashMapExtension;
import com.alfindustries.achatserver.util.Library.util.Messages.MessageHandler;
import com.alfindustries.achatserver.util.Library.util.User;
import com.alfindustries.achatserver.util.Library.util.WebsocketExtension;
import com.google.gson.JsonObject;
import lombok.experimental.ExtensionMethod;
import org.java_websocket.WebSocket;
import org.java_websocket.handshake.ClientHandshake;
import org.java_websocket.server.WebSocketServer;

import java.net.InetSocketAddress;
import java.util.HashMap;
import java.util.UUID;
import java.util.logging.Level;
import java.util.logging.Logger;

@ExtensionMethod({WebsocketExtension.class, HashMapExtension.class})
public abstract class AChatServer extends WebSocketServer {
    private final HashMap<String, WebSocket> sessionList = new HashMap<>();
    private static final Logger LOGGER = Logger.getLogger(AChatServer.class.getName());

    public AChatServer(InetSocketAddress address) {
        super(address);
    }

    @Override
    public void onOpen(WebSocket conn, ClientHandshake handshake) {
        String id = UUID.randomUUID().toString();
        while (sessionList.containsKey(id)) {
            id = UUID.randomUUID().toString();
        }
        User user = new User(id, new JsonObject());
        conn.setAttachment(user);

        sessionList.put(conn);
    }

    @Override
    public void onClose(WebSocket conn, int code, String reason, boolean remote) {
        String output = MessageHandler.sendMessage("disconnection", conn, "");
        broadcast(output);

        sessionList.remove(conn);
    }

    @Override
    public void onMessage(WebSocket conn, String message) {
        broadcast(message);
    }

    @Override
    public void onError(WebSocket conn, Exception ex) {
        LOGGER.log(Level.SEVERE, "Socket failure", ex);
    }

    @Override
    public void onStart() {
        System.out.println("Server started on " + getAddress().getHostName()+":"+getPort());
    }

    public HashMap<String, WebSocket> getSessionList() {
        return sessionList;
    }
}
