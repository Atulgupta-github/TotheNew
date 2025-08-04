package DesignPattern.builder;

public class BuilderPatternImp {

    public static void main(String[] args) {
        User user = new User.UserBuilder()
                        .setUserId(12)
                        .setUserName("Atul")
                        .setAge(26)
                        .build();

        System.out.println("UserId: " + user.getUserId());
        System.out.println("UserName: " + user.getUserName());
        System.out.println("Age: " + user.toString());
    }
}

class User {

    // Fields made final to make the object immutable
    private final int userId;
    private final String userName;
    private final int age;

    // Private constructor that accepts builder object
    private User(UserBuilder builder) {
        this.userId = builder.userId;
        this.userName = builder.userName;
        this.age = builder.age;
    }

    // Getters
    public int getUserId() {
        return userId;
    }

    public String getUserName() {
        return userName;
    }

    public int getAge() {
        return age;
    }
    
    

    @Override
	public String toString() {
		return "User [userId=" + userId + ", userName=" + userName + ", age=" + age + "]";
	}



	// Static nested Builder class
    public static class UserBuilder {
        private int userId;
        private String userName;
        private int age;

        // Setter methods return 'this' for method chaining
        public UserBuilder setUserId(int userId) {
            this.userId = userId;
            return this;
        }

        public UserBuilder setUserName(String userName) {
            this.userName = userName;
            return this;
        }

        public UserBuilder setAge(int age) {
            this.age = age;
            return this;
        }

        // Build method returns the final User object
        public User build() {
            return new User(this);
        }
    }
}
