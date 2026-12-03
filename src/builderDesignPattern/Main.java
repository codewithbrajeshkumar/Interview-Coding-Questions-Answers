package builderDesignPattern;

public class Main {
    public static void main(String[] args) {
        User user1 = new User.UserBuilder()
                .setEmailId("brajesh@gmail.com")
                .setUserName("Brajesh Kumar")
                .setUserId("USER01")
                .build();

        System.out.println(user1);

        User user2 = User.UserBuilder.builder()
                .setEmailId("soni@gmail.com")
                .setUserName("Soni Singh")
                .setUserId("USER02")
                .build();
        System.out.println(user2);


    }
}
