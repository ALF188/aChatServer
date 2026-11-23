package com.alfindustries.achatserver;

import com.alfindustries.achatserver.util.Library.AChatServer;
import com.alfindustries.achatserver.util.Library.util.Messages.Message;
import com.alfindustries.achatserver.util.Library.util.Messages.MessageHandler;
import com.alfindustries.achatserver.util.Library.util.User;
import com.alfindustries.achatserver.util.Library.util.WebsocketExtension;
import com.alfindustries.achatserver.Handler.ReceiveMessage;
import com.alfindustries.achatserver.util.UserList;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import lombok.experimental.ExtensionMethod;
import org.java_websocket.WebSocket;
import org.java_websocket.handshake.ClientHandshake;

import java.io.IOException;
import java.net.InetSocketAddress;

@ExtensionMethod({WebsocketExtension.class})
public class SimpleServer extends AChatServer {
    private static final UserList userList = new UserList();
    private static final UsernameServer usernameServer;
    private static final Gson gson = new Gson();

    static {
        try {
            usernameServer = new UsernameServer(userList);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public SimpleServer(InetSocketAddress address) throws IOException {
        super(address);

        ReceiveMessage.setUserList(userList);
    }

    @Override
    public void onOpen(WebSocket conn, ClientHandshake handshake) {
        super.onOpen(conn, handshake);

        System.out.println(conn.get().id() + " connected.");
    }

    @Override
    public void onClose(WebSocket conn, int code, String reason, boolean remote) {
        super.onClose(conn, code, reason, remote);
        System.out.println(conn.get().id() + " disconnected.");
        userList.removeUser(conn.get().getAsString("username"));
    }

    @Override
    public void onMessage(WebSocket conn, String message) {
        Message input = gson.fromJson(message, Message.class);
        if(!input.messageType().equals("connection")) {
            super.onMessage(conn, message);
        }else{
            input.user().addProperty("userList", gson.toJsonTree(userList));
            super.onMessage(conn, gson.toJson(input));
        }


        System.out.println(message);

        ReceiveMessage.receiveMessage(conn, message);
    }

    @Override
    public void onStart() {
        super.onStart();
    }
}
