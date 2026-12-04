package com.alfindustries.achatserver.util;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * List of previously sent messages <br>
 * Limits list to 500 message <br>
 * Stores messages in readable format
 */
public class MessageList {
    private final Deque<String> messageList;

    /**
     * Creates new MessageList with initial capacity of 500
     */
    public MessageList() {
        messageList = new ArrayDeque<>(500);
    }

    /**
     * Adds message to the list
     * @param message Human-readable message
     */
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
