package org.carousell.service;

import org.carousell.model.User;

import java.util.HashMap;
import java.util.Map;

public class UserService {
    private final Map<String, User> users = new HashMap<>();
    public String register(String username) {
        String key = username.toLowerCase();
        if (users.containsKey(key)){
            return "Error - user already existing";
        }
        users.put(key, new User(username));
        return "Success";
    }

}
