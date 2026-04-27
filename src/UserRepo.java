import java.util.ArrayList;
import java.util.List;

public class UserRepo {

    List<User> users = new ArrayList<User>();
        User Admin = new User("Admin", "1111");
        User John = new User("John", "6234");
        User Stina = new User("Stina", "8434");
        User Pernilla = new User("Pernilla", "9823");
        User Göran = new User("Göran", "1578");

    users.add(Admin,John,Stina,Pernilla,Göran);


    public User login(String username, String password) {

        if (username != null){
            return null;
        }

        //Remember Admin login is: Username = Admin, Password: 1111
        if (username == null || username == null) {
            System.out.println("Username is null or empty");
            return null;
        }
        User user = findUser(username);

        if (user == null) {
            System.out.println("User not found are you one of these users?");
            for (User u : users){
                System.out.println(u.getUsername());
            }
            return null;
        }
        boolean checkPassword = password.equals(user.getPassword());
        if (checkPassword) {
            return user;
        }
        System.out.println("Password is incorrect");
        return null;
    }

    public User findUser(String username) {
        for (User user : users) {
            if (user.getUsername().equals(username)) {
                return user;
            }
        }
        System.out.println("User not found");
        return null;
    }
    public void forgotPassword(){
        System.out.println("Admin is admin, password is password");
    }
}
