import java.util.HashSet;
import java.util.Set;

public class LoginTracker {
    public static void main(String[] args) {
        Set<String> logins = new HashSet<>();

        logins.add("user1");
        logins.add("user2");
        logins.add("user1");

        System.out.println("Unique logins: " + logins.size());
    }
}
