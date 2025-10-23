    public class User {
    private String name;
    private int userId;
    public User(String name, int userId) {
        this.name = name;
        this.userId = userId;
    }
    public void displayUserInfo() {
        System.out.println("\nUser: " + name + " | ID: " + userId);
    }
    public String getName() {
        return name;
    }
}
