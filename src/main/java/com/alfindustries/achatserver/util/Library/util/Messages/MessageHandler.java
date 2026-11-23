package com.alfindustries.achatserver.util.Library.util.Messages;

import com.alfindustries.achatserver.util.Library.util.User;
import com.alfindustries.achatserver.util.Library.util.WebsocketExtension;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import lombok.experimental.ExtensionMethod;
import org.java_websocket.WebSocket;

@ExtensionMethod({WebsocketExtension.class})
public class MessageHandler {
    private static final Gson gson = new Gson();

    public static String sendMessage(String messageType, WebSocket session, String message) {
        Message output = new Message(messageType, session.getAttachment(), message);

        return gson.toJson(output);
    }

    public static String sendMessage(String messageType, User user, String message) {
        Message output = new Message(messageType, user, message);

        return gson.toJson(output);
    }

    public static String sendMessage(String messageType, WebSocket session, JsonObject message) {
        String jsonMessage = gson.toJson(message);
        return sendMessage(messageType, session, jsonMessage);
    }

    public static String sendMessage(String messageType, User user, JsonObject message) {
        String jsonMessage = gson.toJson(message);
        return sendMessage(messageType, user, jsonMessage);
    }
}
