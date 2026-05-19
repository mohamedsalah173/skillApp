package models;

import java.util.*;

public class User {
    private int userId;
    private String username;
    private String email;
    private String password;
    private String fullName;
    private Date registrationDate;
    private List<Integer> enrolledSkills; // List of skill IDs

    public User() {
        this.enrolledSkills = new ArrayList<>();
        this.registrationDate = new Date();
    }

    public User(String username, String email, String password, String fullName) {
        this();
        this.username = username;
        this.email = email;
        this.password = password;
        this.fullName = fullName;
    }

    // Getters and Setters
    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public Date getRegistrationDate() {
        return registrationDate;
    }

    public void setRegistrationDate(Date registrationDate) {
        this.registrationDate = registrationDate;
    }

    public List<Integer> getEnrolledSkills() {
        return enrolledSkills;
    }

    public void addEnrolledSkill(int skillId) {
        this.enrolledSkills.add(skillId);
    }

    public void removeEnrolledSkill(int skillId) {
        this.enrolledSkills.remove(Integer.valueOf(skillId));
    }

    @Override
    public String toString() {
        return "User{" +
                "userId=" + userId +
                ", username='" + username + '\'' +
                ", email='" + email + '\'' +
                ", fullName='" + fullName + '\'' +
                ", enrolledSkills=" + enrolledSkills +
                '}';
    }
}

