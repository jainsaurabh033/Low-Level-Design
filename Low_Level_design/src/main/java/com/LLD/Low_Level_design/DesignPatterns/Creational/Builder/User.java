package com.LLD.Low_Level_design.DesignPatterns.Creational.Builder;

public class User {
    private String name;
    private int age;
    private String city;
    private String profession;
    private boolean isEmployed;

    private User(Builder builder){
        this.name = builder.name;
        this.age = builder.age;
        this.city = builder.city;
        this.profession = builder.profession;
        this.isEmployed = builder.isEmployed;
    }

    public static class Builder{
        private String name;
        private int age;
        private String city;
        private String profession;
        private boolean isEmployed;

        public Builder(String name){
            this.name = name;
        }

        public Builder setAge(int age){
            this.age = age;
            return this;
        }

        public Builder setCity(String city){
            this.city = city;
            return this;
        }

        public Builder setProfession(String profession){
            this.profession = profession;
            return this;
        }

        public Builder setIsEmployed(boolean isEmployed){
            this.isEmployed = isEmployed;
            return this;
        }

        public User build(){
            return new User(this);
        }
    }

    @Override
    public String toString(){
        return "User{" + "name='" + name + '\'' +
                ", age=" + age +
                ", city='" + city + '\'' +
                ", profession='" + profession + '\'' +
                ", isEmployed=" + isEmployed +
                '}';
    }
}
