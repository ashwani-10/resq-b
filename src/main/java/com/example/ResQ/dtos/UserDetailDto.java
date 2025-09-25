package com.example.ResQ.dtos;

public class UserDetailDto {
    String name;
    String gender;
    int age;
    String aadhaarNumber;

    public UserDetailDto() {
    }

    public UserDetailDto(String name, String gender, int age, String aadhaarNumber) {
        this.name = name;
        this.gender = gender;
        this.age = age;
        this.aadhaarNumber = aadhaarNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getAadhaarNumber() {
        return aadhaarNumber;
    }

    public void setAadhaarNumber(String aadhaarNumber) {
        this.aadhaarNumber = aadhaarNumber;
    }

    @Override
    public String toString() {
        return "UserDetailDto{" +
                "name='" + name + '\'' +
                ", gender='" + gender + '\'' +
                ", age=" + age +
                ", aadhaarNumber='" + aadhaarNumber + '\'' +
                '}';
    }
}
