class Login<T, U> {
    private T username;
    private U password;

    Login(T u, U p) {
        username = u;
        password = p;
    }

    void check(T u, U p) {
        if (username.equals(u) && password.equals(p)) {
            System.out.println("Login Successful!");
        } else {
            System.out.println("Access Denied!");
            System.exit(0);
        }
    }
}

public class Task3 {
    public static void main(String[] args) {
        Login<String, String> obj = new Login<>("admin", "1234");

        obj.check("admin", "1234"); // test
    }
}