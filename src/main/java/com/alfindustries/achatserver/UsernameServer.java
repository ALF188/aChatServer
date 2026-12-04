package com.alfindustries.achatserver;

import com.alfindustries.achatserver.util.UserList;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;

import static com.alfindustries.achatserver.Constants.Username.*;

public class UsernameServer {

    /**
     * Creates a web server that returns whether a given username is available
     * @param userList Static reference to a {@link UserList}
     */
    public UsernameServer(UserList userList, InetSocketAddress address) throws IOException {

        HttpServer httpServer = HttpServer.create(address, 0);

        httpServer.createContext("/check-username", exchange -> {
            String query = exchange.getRequestURI().getQuery();
            String username = "";

            if (query != null && query.startsWith("username="))
                username = query.substring(9);

            boolean isAvailable = !username.isBlank() && validateUsername(username) && !userList.checkUser(username);

            String response;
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
        System.out.println("Username server started on " + address.getHostName() + ":" + address.getPort() + "/check-username");
    }

    /// Checks if username matches regex pattern of any alphanumeric values with 1-15 characters
    private boolean validateUsername(String username) {
        return USERNAME_PATTERN.matcher(username).matches();
    }
}
