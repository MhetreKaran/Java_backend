public class UserProfile {
    String name;
    int age;
    String email;
    boolean isActive;

    public void userInfo() {
        System.out.println("user name" + name);
        System.out.println("user age" + age);
        System.out.println("user email" + email);
        System.out.println("user isActive" + isActive);
    }

    public static void main(String[] args) {

        UserProfile user = new UserProfile();
        user.name = "Karan";
        user.age = 25;
        user.email = "karan@gmail.com";
        user.isActive = false;

        user.userInfo();

    }
}
