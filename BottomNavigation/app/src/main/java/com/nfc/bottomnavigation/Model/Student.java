package com.nfc.bottomnavigation.Model;

public class Student {

    private String name;
    private int profile;

    private String student_id;

    private String id;
    private int age;
    private String email;

    public Student() {

    }

    public Student(String name, String student_id, int profile) {
        this.name = name;
        this.student_id = student_id;
        this.profile = profile;
    }

    public Student(String name, int profile, String student_id, String id, int age, String email) {
        this.name = name;
        this.profile = profile;
        this.student_id = student_id;
        this.id = id;
        this.age = age;
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getProfile() {
        return profile;
    }

    public void setProfile(int profile) {
        this.profile = profile;
    }

    public String getStudent_id() {
        return student_id;
    }

    public void setStudent_id(String student_id) {
        this.student_id = student_id;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
