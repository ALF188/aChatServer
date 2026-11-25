package com.alfindustries.achatserver.util.Library.util;

import com.google.gson.JsonObject;

public class Constants {
    public static final User SYSTEM_USER = new User("SYSTEM", new JsonObject());

    static {
        SYSTEM_USER.addProperty("username", "SYSTEM");
    }
}
