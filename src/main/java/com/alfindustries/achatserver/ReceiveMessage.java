package com.alfindustries.achatserver;

import io.github.alf188.WebsocketServer.util.messages.*;
import io.github.alf188.WebsocketServer.util.*;
import com.alfindustries.achatserver.util.MessageList;
import com.alfindustries.achatserver.util.UserList;
import com.google.gson.Gson;
import lombok.experimental.ExtensionMethod;
import org.java_websocket.WebSocket;

import static io.github.alf188.WebsocketServer.util.Constants.*;

/**
 * Handles incoming messages <br>
 * <b>NOTE: Set your userList and messageList using {@link #setUserList(UserList)} and {@link #setMessageList(MessageList)}</b>
 */
@ExtensionMethod({WebsocketExtension.class})
public class ReceiveMessage {
    private static final Gson gson = new Gson();
    private static UserList userList;
    private static MessageList messageList;

    /**
     * Sets {@link #userList}
     * @param userList Static reference to userList
     */
    public static void setUserList(UserList userList) {
        ReceiveMessage.userList = userList;
    }

    /**
     * Sets {@link #messageList}
     * @param messageList Static reference to messageList
     */
    public static void setMessageList(MessageList messageList) {
        ReceiveMessage.messageList = messageList;
    }

    /**
     * Handle incoming message
     * @param session {@link WebSocket} of incoming message
     * @param message Raw JSON message in {@link Message} object format
     */
    public static void receiveMessage(WebSocket session, String message) {
        Message input = gson.fromJson(message, Message.class);

        if (input.messageType().equals("connection")) {
            String username = input.user().getAsString("username");
            session.get().addProperty("username", username);
            userList.addUser(username);

            String output = MessageHandler.sendMessage("messageList", SYSTEM_USER, gson.toJson(messageList.getMessageList()));
            session.send(output);

            input.user().addProperty("userList", gson.toJsonTree(userList));
            session.send(gson.toJson(input));

            Message welcomeMessage = new Message("welcome", session.get(), "");
            String welcomeOutput = gson.toJson(welcomeMessage);
            session.send(welcomeOutput);
        } else if (input.messageType().equals("request")) {
            String request = input.message();

            if (request.equals("messageList")) {
                String output = MessageHandler.sendMessage("messageList", SYSTEM_USER, gson.toJson(messageList.getMessageList()));
                session.send(output);
            }
        }

        addToMessageList(message);
    }

    /**
     * Add message to messageList <br>
     * Passed message from {@link #receiveMessage(WebSocket, String)}
     * @param message Raw JSON message in {@link Message} object format
     */
    public static void addToMessageList(String message) {
        Message input = gson.fromJson(message, Message.class);
        String username = input.user().getAsString("username");

        if (input.messageType().equals("message")) {
            String data = input.message();

            String output = username + "> " + data;

            messageList.addMessage(output);
        }

        if (input.messageType().equals("connection")) {
            messageList.addMessage("+" + username);
        }

        if (input.messageType().equals("disconnection")) {
            messageList.addMessage("-" + username);
        }
    }
}
