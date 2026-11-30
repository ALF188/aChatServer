package com.alfindustries.achatserver;

import com.alfindustries.achatserver.util.UserList;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;

import static com.alfindustries.achatserver.Constants.Server.*;
import static com.alfindustries.achatserver.Constants.Username.*;

public class UsernameServer {

    public UsernameServer(UserList userList) throws IOException {

        HttpServer httpServer = HttpServer.create(new InetSocketAddress(SERVER_ADDR, USERNAME_PORT), 0);

        httpServer.createContext("/check-username", exchange -> {
            String query = exchange.getRequestURI().getQuery();
            String username = "";

            if (query != null && query.startsWith("username="))
                username = query.substring(9);

            boolean isAvailable = !username.isBlank() && validateUsername(username) && !userList.checkUser(username);

            String response = "";
            if (isAvailable) {
                response = "AVAILABLE";
            } else {
                response = "TAKEN";
            }

            exchange.sendResponseHeaders(200, response.length());
            try (OutputStream stream = exchange.getResponseBody()) {
                stream.write(response.getBytes());
            }
         });

        httpServer.start();
        System.out.println("Username server started on " + SERVER_ADDR + ":" + USERNAME_PORT + "/check-username");
    }

    private boolean validateUsername(String username) {
        return USERNAME_PATTERN.matcher(username).matches();
    }
}
