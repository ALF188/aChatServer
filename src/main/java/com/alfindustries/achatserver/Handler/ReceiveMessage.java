package com.alfindustries.achatserver.Handler;

import com.alfindustries.achatserver.util.Library.util.Messages.Message;
import com.alfindustries.achatserver.util.Library.util.WebsocketExtension;
import com.alfindustries.achatserver.util.UserList;
import com.google.gson.Gson;
import lombok.experimental.ExtensionMethod;
import org.java_websocket.WebSocket;

@ExtensionMethod({WebsocketExtension.class})
public class ReceiveMessage {
    private static final Gson gson = new Gson();
    private static UserList userList;

    public static void setUserList(UserList userList) {
        ReceiveMessage.userList = userList;
    }

    public static void receiveMessage(WebSocket session, String message) {
        Message input = gson.fromJson(message, Message.class);

        if (input.messageType().equals("connection")) {
            String username = input.user().getAsString("username");
            session.get().addProperty("username", username);
            userList.addUser(username);
        }
    }
}
