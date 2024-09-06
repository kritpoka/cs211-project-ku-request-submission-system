package ku.cs.services;

public class Credential {
    private static String username;

    public static void set(String username) {
        Credential.username = username;
    }

    public static String getUsername(){
        return username;
    }

    public static void clear() {
        Credential.username = null;
    }
}
