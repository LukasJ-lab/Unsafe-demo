public class Main {

    public static void main(String[] args) {
        UserRepo repo = new UserRepo();

        System.out.println("Welcome to the safest place on earth");
        System.out.println("press 1 for login");
        System.out.println("press 2 for forgot password");

        repo.login("admin", "password");

    }
}