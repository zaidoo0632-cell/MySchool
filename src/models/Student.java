package models;

public class Student extends Person {
    String phone;

    public Student(String name, int age, String phone) {
        super(name, age);
        this.phone = phone;
    }
    @Override
    public String getData() {
        return this.getName() + ", " + this.getAge() + ", " + this.getPhone();
    }


    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public Student() {


    }


}

