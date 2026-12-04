package com.alfindustries.achatserver;

import io.github.alf188.WebsocketServer.*;
import io.github.alf188.WebsocketServer.util.messages.*;
import com.alfindustries.achatserver.Handler.ReceiveMessage;
import com.alfindustries.achatserver.util.MessageList;
import com.alfindustries.achatserver.util.UserList;
import com.google.gson.Gson;
import io.github.alf188.WebsocketServer.util.WebsocketExtension;
import lombok.experimental.ExtensionMethod;
import org.java_websocket.WebSocket;
import org.java_websocket.handshake.ClientHandshake;

import java.io.IOException;
import java.net.InetSocketAddress;

/**
 * Websocket server extending {@code io.github.alf18.WebsocketServer}
 */
@ExtensionMethod({WebsocketExtension.class})
public class SimpleServer extends WebsocketServer {
    private static final UserList userList = new UserList();
    private static UsernameServer usernameServer;
    private static final Gson gson = new Gson();
    private static final MessageList messageList = new MessageList();

    public SimpleServer(InetSocketAddress address, InetSocketAddress usernameAddress) throws IOException {
        super(address);

        ReceiveMessage.setUserList(userList);
        ReceiveMessage.setMessageList(messageList);

        usernameServer = new UsernameServer(userList, usernameAddress);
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

        messageList.addMessage("-" + conn.get().getAsString("username"));
    }

    @Override
    public void onMessage(WebSocket conn, String message) {
        Message input = gson.fromJson(message, Message.class);
        if (input.messageType().equals("connection")) {
            input.user().addProperty("userList", gson.toJsonTree(userList));
            for (WebSocket socket : getSessionList().values()) {
                if(!socket.equals(conn)){
                    socket.send(gson.toJson(input));
                }
            }

        }
        if (input.messageType().equals("message")) {
            super.onMessage(conn, message);
        }


        System.out.println(message);

        ReceiveMessage.receiveMessage(conn, message);
    }

    @Override
    public void onStart() {
        super.onStart();
    }
}
