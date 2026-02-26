package com.web.test;

public class Alien {
    private int UserId;
    private String UserName;

    public int getUserId() {
        return UserId;
    }

    public void setUserId(int userId) {
        UserId = userId;
    }

    public String getUserName() {
        return UserName;
    }

    public void setUserName(String userName) {
        UserName = userName;
    }

    @Override
    public String toString() {
        return "Alien{" +
                "UserId=" + UserId +
                ", UserName='" + UserName + '\'' +
                '}';
    }
}
