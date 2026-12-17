class User {
    String username;
    int attempts = 0;
    boolean locked = false;
    static int maxAttempts = 3;

    static {
        System.out.println("Security Policy Loaded!");
    }

    User(String name) {
        username = name;
    }

    void login(boolean correctPassword) {
        if (!isEligible(this)) {
            System.out.println(username + " Account Locked!");
            return;
        }

        if (correctPassword) {
            System.out.println(username + " Login Successful!");
            attempts = 0;
        } else {
            attempts++;
            System.out.println(username + " Incorrect Password!");

            if (attempts >= maxAttempts) {
                locked = true;
                System.out.println(username + " Account Locked!");
            }
        }
    }

    static boolean isEligible(User u) {
        return !u.locked && u.attempts < maxAttempts;
    }

    public static void main(String[] args) {
        User u1 = new User("Kishore");
        User u2 = new User("Arun");
        User u3 = new User("Rahul");

        u1.login(true);

        u2.login(false);
        u2.login(false);
        u2.login(false);

        u3.login(false);
        u3.login(true);

        System.out.println("Kishore Eligible: " + isEligible(u1));
        System.out.println("Arun Eligible: " + isEligible(u2));
        System.out.println("Rahul Eligible: " + isEligible(u3));
    }
}
