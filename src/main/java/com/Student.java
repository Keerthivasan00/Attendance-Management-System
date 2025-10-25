package com;

public class Student {
    private String Roll_No;
    private String name;
    private String email;
    private String password;
    private String course;
    private String qualification;
    private String age;
    private String role;
    private String mobile;

    public String getRoll_No() { return Roll_No; }
    public void setRoll_No(String roll_No) { Roll_No = roll_No; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }

    public String getQualification() { return qualification; }
    public void setQualification(String qualification) { this.qualification = qualification; }

    public String getAge() { return age; }
    public void setAge(String age) { this.age = age; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public String getMobile() { return mobile; }
    public void setMobile(String mobile) { this.mobile = mobile; }
}
