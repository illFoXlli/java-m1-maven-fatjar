package com.foxx;

import com.google.gson.Gson;

class User {
    String name;
    String lastName;

    User(String name, String lastName) {
        this.name = name;
        this.lastName = lastName;
    }
}

public class App {
    public static void main(String[] args) {
        User user = new User("Denys", "Rud");
        Gson gson = new Gson();

        System.out.println(gson.toJson(user));
    }
}