package com.alfindustries.achatserver;

import java.util.regex.Pattern;

public class Constants {

    public static class Server {
        public static final String SERVER_ADDR = "localhost";
        public static final int CHAT_PORT = 8080;
        public static final int USERNAME_PORT = 8081;
    }

    public static class Username {
        public static final Pattern USERNAME_PATTERN = Pattern.compile("^[a-zA-Z0-9]{1,15}$");
    }
}
