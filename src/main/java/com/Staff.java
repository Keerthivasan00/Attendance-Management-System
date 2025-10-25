package com;

public class Staff {
    private String Staff_ID;
    private String name;
    private String email;
    private String password;
    private String qualification;
    private String experience;
    private String role;
    private String mobile;
    private String gender;

    public String getStaff_ID() { return Staff_ID; }
    public void setStaff_ID(String staff_ID) { Staff_ID = staff_ID; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getQualification() { return qualification; }
    public void setQualification(String qualification) { this.qualification = qualification; }

    public String getExperience() { return experience; }
    public void setExperience(String experience) { this.experience = experience; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public String getMobile() { return mobile; }
    public void setMobile(String mobile) { this.mobile = mobile; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }
}
