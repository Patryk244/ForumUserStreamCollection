package com.kodilla.stream.forumuser;

import java.time.LocalDate;

public class ForumUser {
    private int identifier;
    private String username;
    private char gender;
    private LocalDate birthDay;
    private int numberOfPosts;

    public ForumUser(int identifier, String username, char gender, int day, int month, int year, int numberOfPosts) {
        this.identifier = identifier;
        this.username = username;
        this.gender = gender;
        this.birthDay = LocalDate.of(year, month, day);
        this.numberOfPosts = numberOfPosts;
    }

    public char getGender() {
        return gender;
    }

    public int getAge() {
        return LocalDate.now().getYear() - birthDay.getYear();
    }

    public int getNumberOfPosts() {
        return numberOfPosts;
    }

    public int getIdentifier() {
        return identifier;
    }

    public String getUsername() {
        return username;
    }

    public LocalDate getBirthDay() {
        return birthDay;
    }

    @Override
    public String toString() {
        return "identifier: " + identifier + ", username: " + username + ", gender: " + gender +
                ", birthDay: " + birthDay + ", numberOfPosts: " + numberOfPosts;
    }
}
