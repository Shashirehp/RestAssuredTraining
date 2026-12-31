package utils;

public class ThreadLocalManager {

    private static ThreadLocal<String> token =
            new ThreadLocal<>();

    public static void setToken(String value) {
        token.set(value);
    }

    public static String getToken() {
        return token.get();
    }

    public static void removeToken() {
        token.remove();
    }
}