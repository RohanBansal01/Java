import java.util.*;

// User class with private fields and Comparable implementation
class User implements Comparable<User> {
    private int id;
    private String name;
    private int age;

    public User(int id, String name, int age) {
        this.setId(id);
        this.setName(name);
        this.setAge(age);
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    // Setters
    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name.trim();
    }

    public void setAge(int age) {
        this.age = age;
    }

    // toString method
    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Age: " + age;
    }

    // Default sorting: by ID Ascending
    @Override
    public int compareTo(User other) {
        return Integer.compare(this.id, other.id);
    }
}
