package models;

import java.util.ArrayList;

public class School {
    String name;
    String address;
    String email;
    String phone;
    ArrayList<Student> students;
    ArrayList<Teacher> teachers;
    ArrayList<Grade> grades;

    public School() {
       this.initObject();
    }

    public School(String name) {
        this.name = name;
        this.initObject();
    }
    private void initObject(){  //create a methode to avoid repeating lines
        this.students = new ArrayList<Student>();
        this.teachers = new ArrayList<Teacher>();
        this.grades = new ArrayList<Grade>();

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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public ArrayList<Student> getStudents() {
        return students;
    }

    public ArrayList<Teacher> getTeachers() {
        return teachers;
    }

    public ArrayList<Grade> getGrades() {
        return grades;
    }


}


