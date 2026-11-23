package com.alfindustries.achatserver.util.Library.util;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import org.java_websocket.WebSocket;

import java.util.List;

public class WebsocketExtension {
    static Gson gson = new Gson();

    @SuppressWarnings("unchecked")
    public static <T> T getProperty(WebSocket webSocket, String property) {
        JsonPrimitive element = webSocket.<User>getAttachment().get(property).getAsJsonPrimitive();

        if (element == null || element.isJsonNull()) {
            return null;
        }
        if (element.isJsonPrimitive()) {
            JsonPrimitive p = element.getAsJsonPrimitive();
            if (p.isString())  return (T) p.getAsString();
            if (p.isBoolean()) return (T) Boolean.valueOf(p.getAsBoolean());
            if (p.isNumber())  return (T) p.getAsNumber();
        }
        if (element.isJsonArray()) {
            return (T) gson.fromJson(element, List.class);
        }
        return (T) element;
    }

    public static void setProperty(WebSocket webSocket, String property, Object value) throws IllegalArgumentException {
        JsonObject properties = get(webSocket).properties();

        switch (value) {
                case String s -> properties.addProperty(property, s);
                case Boolean b -> properties.addProperty(property, b);
                case Number number -> properties.addProperty(property, number);
                case Character c -> properties.addProperty(property, c);
                case null, default ->
                        throw new IllegalArgumentException("Invalid Object. Must be of type: String, Boolean, Number, or Character");
            }

    }

    public static User get(WebSocket webSocket) {
        return webSocket.<User>getAttachment();
    }
}
