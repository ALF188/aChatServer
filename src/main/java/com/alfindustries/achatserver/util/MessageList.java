package com.alfindustries.achatserver.util;

import java.util.ArrayDeque;
import java.util.Deque;

public class MessageList {
    private final Deque<String> messageList;

    public MessageList() {
        messageList = new ArrayDeque<>(500);
    }

    public void addMessage(String message) {
        if(messageList.size() >= 500) {
            messageList.pollFirst();
        }
        messageList.offerLast(message);
    }

    public Deque<String> getMessageList() {
        return messageList;
    }

}
