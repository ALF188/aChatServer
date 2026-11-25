package com.alfindustries.achatserver.Handler;

import com.alfindustries.achatserver.util.Library.util.Messages.Message;
import com.alfindustries.achatserver.util.Library.util.Messages.MessageHandler;
import com.alfindustries.achatserver.util.Library.util.WebsocketExtension;
import com.alfindustries.achatserver.util.MessageList;
import com.alfindustries.achatserver.util.UserList;
import com.google.gson.Gson;
import lombok.experimental.ExtensionMethod;
import org.java_websocket.WebSocket;

import static com.alfindustries.achatserver.util.Library.util.Constants.*;

@ExtensionMethod({WebsocketExtension.class})
public class ReceiveMessage {
    private static final Gson gson = new Gson();
    private static UserList userList;
    private static MessageList messageList;

    public static void setUserList(UserList userList) {
        ReceiveMessage.userList = userList;
    }

    public static void setMessageList(MessageList messageList) {
        ReceiveMessage.messageList = messageList;
    }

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
        } else if (input.messageType().equals("request")) {
            String request = input.message();

            if (request.equals("messageList")) {
                String output = MessageHandler.sendMessage("messageList", SYSTEM_USER, gson.toJson(messageList.getMessageList()));
                session.send(output);
            }
        }

        addToMessageList(message);
    }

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
