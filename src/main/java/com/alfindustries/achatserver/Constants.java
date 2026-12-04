package com.alfindustries.achatserver;

import java.util.regex.Pattern;

public class Constants {
    public static class Username {
        /// Any alphanumeric digit between 1-15 characters in length
        public static final Pattern USERNAME_PATTERN = Pattern.compile("^[a-zA-Z0-9]{1,15}$");
    }
}
