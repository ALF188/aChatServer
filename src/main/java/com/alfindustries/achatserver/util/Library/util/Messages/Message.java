package com.alfindustries.achatserver.util.Library.util.Messages;

import com.alfindustries.achatserver.util.Library.util.User;

public record Message(String messageType, User user, String message) {
}
