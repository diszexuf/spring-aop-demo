package com.github.diszexuf.aop.aopproject.utils;

public final class UserContext {

    private static final ThreadLocal<String> USERNAME = new ThreadLocal<>();

    private UserContext() {

    }

    public static String getUesrname() {
        return USERNAME.get();
    }

    public static void setUsername(String username) {
        USERNAME.set(username);
    }
}
