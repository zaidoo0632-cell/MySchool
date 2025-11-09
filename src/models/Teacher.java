package models;

public class Teacher extends Person {

    Float salary;

    public Teacher(Float salary) {
        this.salary = salary;

    }


    public Float getSalary() {
        return salary;
    }

    public void setSalary(Float salary) {
        this.salary = salary;
    }

    public Teacher() {


    }

    @Override
    public String getData() {
        return this.getName()+ " " +this.getAge()+ " " + this.getSalary();
    }
}
