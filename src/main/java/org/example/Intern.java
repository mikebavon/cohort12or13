package org.example;

public class Intern {

    private String name;
    private String address;
    private String phoneNumber;
    private String course;

    private Intern(){}

    public static class Builder{
        private String name;
        private String address;
        private String phoneNumber;
        private String course;

        public Builder name(String name){
            this.name = name;
            return this;
        }

        public Builder address(String address){
            this.address = address;
            return this;
        }

        public Builder phoneNumber(String phoneNumber){
            this.phoneNumber = phoneNumber;
            return this;
        }

        public Builder course(String course){
            this.course = course;
            return this;
        }

        public Intern build(){
            Intern intern = new Intern();

            intern.name = this.name;
            intern.address = this.address;
            intern.phoneNumber = this.phoneNumber;
            intern.course = this.course;

            return intern;
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public void print(){
        System.out.println(name + " " + address + " " + phoneNumber + " "  + course);
    }
}
