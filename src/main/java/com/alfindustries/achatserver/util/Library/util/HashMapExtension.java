package com.alfindustries.achatserver.util.Library.util;

import lombok.experimental.ExtensionMethod;
import org.java_websocket.WebSocket;

import java.util.HashMap;

@ExtensionMethod({WebsocketExtension.class})
public class HashMapExtension {
    public static void put(HashMap<String, WebSocket> hashMap, WebSocket conn) {
        hashMap.put(conn.get().id(), conn);
    }

    public static void remove(HashMap<String, WebSocket> hashMap, WebSocket conn) {
        hashMap.remove(conn.get().id());
    }
}
