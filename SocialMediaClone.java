import java.util.*;

class User {
    String username, password;

    User(String u, String p) {
        username = u;
        password = p;
    }
}

class Post {
    String owner;
    String content;
    String imagePath;
    int likes;
    ArrayList<String> comments = new ArrayList<>();

    Post(String owner, String content, String imagePath) {
        this.owner = owner;
        this.content = content;
        this.imagePath = imagePath;
    }
}

public class SocialMediaClone {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<User> users = new ArrayList<>();
    static ArrayList<Post> posts = new ArrayList<>();

    static final String ADMIN_USER = "pooji";
    static final String ADMIN_PASS = "pooji@20";

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n1.Register\n2.User Login\n3.Admin Login\n4.Exit");
            System.out.print("Enter your choice: ");
            int ch = Integer.parseInt(sc.nextLine());

            switch (ch) {
                case 1 -> register();
                case 2 -> login();
                case 3 -> adminLogin();
                case 4 -> {
                    System.out.println("Exiting application...");
                    System.exit(0);
                }
                default -> System.out.println("Invalid choice, please try again.");
            }
        }
    }

    static void register() {
        System.out.print("Username: ");
        String u = sc.nextLine();
        System.out.print("Password: ");
        String p = sc.nextLine();

        users.add(new User(u, p));
        System.out.println("Registration successful!");
    }

    static void login() {
        System.out.print("Username: ");
        String u = sc.nextLine();
        System.out.print("Password: ");
        String p = sc.nextLine();

        for (User user : users) {
            if (user.username.equals(u) && user.password.equals(p)) {
                System.out.println("Login successful!");
                userMenu(u);
                return;
            }
        }

        System.out.println("Invalid Credentials");
    }

    static void adminLogin() {
        System.out.print("Admin Username: ");
        String u = sc.nextLine();
        System.out.print("Admin Password: ");
        String p = sc.nextLine();

        if (u.equals(ADMIN_USER) && p.equals(ADMIN_PASS)) {
            System.out.println("Admin login successful!");
            adminMenu();
        } else {
            System.out.println("Invalid Admin Credentials");
        }
    }

    static void userMenu(String currentUser) {

        while (true) {
            System.out.println("\n1.Create Post");
            System.out.println("2.View Posts");
            System.out.println("3.Like Post");
            System.out.println("4.Comment");
            System.out.println("5.Edit My Post");
            System.out.println("6.Delete My Post");
            System.out.println("7.Delete My Account");
            System.out.println("8.Logout");

            System.out.print("Enter your choice: ");
            int ch = Integer.parseInt(sc.nextLine());

            switch (ch) {
                case 1 -> createPost(currentUser);
                case 2 -> viewPosts();
                case 3 -> likePost();
                case 4 -> commentPost();
                case 5 -> editMyPost(currentUser);
                case 6 -> deleteMyPost(currentUser);
                case 7 -> {
                    deleteMyAccount(currentUser);
                    return;
                }
                case 8 -> {
                    System.out.println("Logged out successfully!");
                    return;
                }
                default -> System.out.println("Invalid choice, please try again.");
            }
        }
    }

    static void adminMenu() {

        while (true) {
            System.out.println("\n1.View Posts");
            System.out.println("2.Edit Any Post");
            System.out.println("3.Delete Any Post");
            System.out.println("4.View Users");
            System.out.println("5.Delete User Account");
            System.out.println("6.Delete Admin Account");
            System.out.println("7.Logout");

            System.out.print("Enter your choice: ");
            int ch = Integer.parseInt(sc.nextLine());

            switch (ch) {
                case 1 -> viewPosts();
                case 2 -> adminEditPost();
                case 3 -> adminDeletePost();
                case 4 -> viewUsers();
                case 5 -> adminDeleteUser();
                case 6 -> {
                    System.out.println("Admin account deleted. Exiting...");
                    System.exit(0);
                }
                case 7 -> {
                    System.out.println("Logged out successfully!");
                    return;
                }
                default -> System.out.println("Invalid choice, please try again.");
            }
        }
    }

    static void createPost(String owner) {

        System.out.println("1.Content Only");
        System.out.println("2.Image Only");
        System.out.println("3.Content + Image");
        System.out.print("Enter your choice: ");
        int choice = Integer.parseInt(sc.nextLine());

        String content = "";
        String image = "";

        if (choice == 1 || choice == 3) {
            System.out.print("Enter Content: ");
            content = sc.nextLine();
        }

        if (choice == 2 || choice == 3) {
            System.out.print("Enter Image Path: ");
            image = sc.nextLine();
        }

        posts.add(new Post(owner, content, image));
        System.out.println("Post created successfully!");
    }

    static void editMyPost(String user) {

        viewPosts();

        System.out.print("Post ID: ");
        int id = Integer.parseInt(sc.nextLine());

        if (id >= 0 && id < posts.size() && posts.get(id).owner.equals(user)) {

            System.out.println("1.Edit Content");
            System.out.println("2.Edit Image");
            System.out.println("3.Edit Both");
            System.out.print("Enter your choice: ");

            int ch = Integer.parseInt(sc.nextLine());

            if (ch == 1 || ch == 3) {
                System.out.print("New Content: ");
                posts.get(id).content = sc.nextLine();
            }

            if (ch == 2 || ch == 3) {
                System.out.print("New Image Path: ");
                posts.get(id).imagePath = sc.nextLine();
            }

            System.out.println("Post updated successfully!");
        } else {
            System.out.println("You can only edit your own posts!");
        }
    }

    static void adminEditPost() {

        viewPosts();

        System.out.print("Post ID: ");
        int id = Integer.parseInt(sc.nextLine());

        if (id >= 0 && id < posts.size()) {

            System.out.println("1.Edit Content");
            System.out.println("2.Edit Image");
            System.out.println("3.Edit Both");
            System.out.print("Enter your choice: ");

            int ch = Integer.parseInt(sc.nextLine());

            if (ch == 1 || ch == 3) {
                System.out.print("New Content: ");
                posts.get(id).content = sc.nextLine();
            }

            if (ch == 2 || ch == 3) {
                System.out.print("New Image Path: ");
                posts.get(id).imagePath = sc.nextLine();
            }

            System.out.println("Post updated successfully!");
        } else {
            System.out.println("Invalid Post ID!");
        }
    }

    static void viewPosts() {

        if (posts.isEmpty()) {
            System.out.println("No posts available.");
            return;
        }

        for (int i = 0; i < posts.size(); i++) {
            Post p = posts.get(i);

            System.out.println("\nID: " + i);
            System.out.println("Owner: " + p.owner);
            System.out.println("Content: " + (p.content.isEmpty() ? "No Content" : p.content));
            System.out.println("Image: " + (p.imagePath.isEmpty() ? "No Image" : p.imagePath));
            System.out.println("Likes: " + p.likes);
            System.out.println("Comments: " + p.comments);
        }
    }

    static void likePost() {

        viewPosts();

        System.out.print("Post ID: ");
        int id = Integer.parseInt(sc.nextLine());

        if (id >= 0 && id < posts.size()) {
            posts.get(id).likes++;
            System.out.println("Post liked successfully!");
        } else {
            System.out.println("Invalid Post ID!");
        }
    }

    static void commentPost() {

        viewPosts();

        System.out.print("Post ID: ");
        int id = Integer.parseInt(sc.nextLine());

        if (id >= 0 && id < posts.size()) {
            System.out.print("Comment: ");
            String c = sc.nextLine();
            posts.get(id).comments.add(c);
            System.out.println("Comment added successfully!");
        } else {
            System.out.println("Invalid Post ID!");
        }
    }

    static void deleteMyPost(String user) {

        viewPosts();

        System.out.print("Post ID: ");
        int id = Integer.parseInt(sc.nextLine());

        if (id >= 0 && id < posts.size() && posts.get(id).owner.equals(user)) {
            posts.remove(id);
            System.out.println("Post deleted successfully!");
        } else {
            System.out.println("You can only delete your own posts!");
        }
    }

    static void adminDeletePost() {

        viewPosts();

        System.out.print("Post ID: ");
        int id = Integer.parseInt(sc.nextLine());

        if (id >= 0 && id < posts.size()) {
            posts.remove(id);
            System.out.println("Post deleted successfully!");
        } else {
            System.out.println("Invalid Post ID!");
        }
    }

    static void deleteMyAccount(String user) {
        users.removeIf(u -> u.username.equals(user));
        posts.removeIf(p -> p.owner.equals(user));
        System.out.println("User account deleted successfully!");
    }

    static void adminDeleteUser() {
        System.out.print("Username To Delete: ");
        String name = sc.nextLine();

        users.removeIf(u -> u.username.equals(name));
        posts.removeIf(p -> p.owner.equals(name));

        System.out.println("User deleted successfully!");
    }

    static void viewUsers() {

        if (users.isEmpty()) {
            System.out.println("No users registered.");
            return;
        }

        System.out.println("Registered Users:");
        for (User u : users) {
            System.out.println(u.username);
        }
    }
}
