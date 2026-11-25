package com.alfindustries.achatserver.util;

import java.util.ArrayList;

public class UserList {

    private final ArrayList<String> arrayList;

    public UserList() {
        this.arrayList = new ArrayList<>();
    }

    public ArrayList<String> getUserList() {
        return arrayList;
    }

    public void addUser(String item) {
        arrayList.add(item);
    }

    public void removeUser(String item) {
        arrayList.remove(item);
    }

    public void clearList() {
        arrayList.clear();
    }

    public int getCount() {
        return arrayList.size();
    }

    public boolean checkUser(String user) {
        return arrayList.contains(user);
    }
}
