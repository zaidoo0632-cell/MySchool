package main;

import models.Person;
import models.School;
import models.Student;
import models.Teacher;
import services.SchoolServices;
import tools.Actions;

import java.util.HashMap;
import java.util.Scanner;


    public class HMI {
    private static SchoolServices schoolServices;

    public static void start() {
        Scanner input = new Scanner(System.in);
        School school = HMI.creatSchool();
        System.out.println("Welcome to ur future in : " + school.getName() + " we are located at " + school.getAddress() + " You can call us in " + school.getPhone() + " or even CONTACT US ! " + school.getEmail());
        String action;
        do {
            System.out.println("\nAvailable commands: addStudent | addTeacher | printAllStudents | findStudent | findTeacher | printAllTeachers | exit");
            System.out.print("Enter your choice: ");
            action = input.nextLine();  // Always use nextLine()

            switch (action) {
                case "addStudent":
                    HMI.addStudent();
                    break;
                case "addTeacher":
                    HMI.addTeacher();
                    break;
                case "printAllStudents":
                    HMI.printAllStudents();
                    break;
                case "printAllTeachers":
                    HMI.printAllTeachers();
                    break;
                    case "findStudent":
                         HMI.printDataPersonByName(Actions.STUDENTS);
                        break;
                        case "findTeacher":
                            HMI.printDataPersonByName(Actions.TEACHERS);
                            break;
                            case "removeStudent":
                                HMI.removePerson(Actions.STUDENTS);
                                break;
                                case "removeTeacher":
                                    HMI.removePerson(Actions.TEACHERS);
                                    break;
                                   case "exit":
                                       System.out.println("Goodbye!");
                                        break;
                                        default:
                                      System.out.println("❌ Unknown command, try again.");
            }

        } while (!action.equals("exit"));
    }

        private static School creatSchool() {

        School school = new School();
        school.setName("School");
        school.setAddress("Ma");
        school.setPhone("123-456-789");
        school.setEmail("abc@def.com");
        HMI.schoolServices = new SchoolServices(school);
        return school;
    }

    private static void addStudent() {
        Student student = new Student();
        HMI.setDataPerson(student);
        HMI.schoolServices.addStudent(student);
    }

    private static void addTeacher() {
        Teacher teacher = new Teacher();
        HMI.setDataPerson(teacher);
        HMI.schoolServices.addTeacher(teacher);
    }

    public static void printAllStudents() {
        for (Student student : HMI.schoolServices.getSchool().getStudents()) {
            System.out.println(student.getData());
        }
    }
        public static void printAllTeachers(){
            for (Teacher teacher : HMI.schoolServices.getSchool().getTeachers()) {
                System.out.println(teacher.getData());

            }

        }
        public static void setDataPerson(Person p) {
            Scanner input = new Scanner(System.in);
            System.out.println("Enter The Name : ");
            p.setName(input.nextLine());
            System.out.println("Enter The age : ");
            p.setAge(Integer.parseInt(input.nextLine()));
            if (p instanceof Teacher) {
                System.out.println("Enter The Salary : ");
                ((Teacher) p).setSalary(Float.parseFloat(input.nextLine()));
            }else if (p instanceof Student) {
                System.out.println("Enter The Phone : ");
                ((Student)p).setPhone(input.nextLine());



            }
        }

        private static void printDataPersonByName(Actions action) {
        Person p = HMI.findPerson(action);
        HMI.printDataPerson(p);

        }

        private static void printDataPerson(Person person) {
            if (person == null) {
                System.out.println("❌ Student Not Found!!");
            }else {
                System.out.println(person.getData());
            }
        }



        private static Person findPerson(Actions action) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter The Name  : ");
        String name = input.nextLine();
        Person p;
         if (action == Actions.STUDENTS) {
             p = HMI.schoolServices.getStudentByName(name);
         }else {
             p=HMI.schoolServices.getTeacherByName(name);
         }

        HMI.schoolServices.getStudentByName(name);
        Student student = HMI.schoolServices.getStudentByName(name);
         return p;
        }

        private static  void removePerson(Actions action) {
        Person p = findPerson(action);
        if (p instanceof Student) {
            HMI.schoolServices.removeStudent((Student)p);

        }else {
            HMI.schoolServices.removeTeacher((Teacher)p);

        }

        }


}











/*public class HMI {
    private static SchoolServices schoolServices;

    public static void start() {
        Scanner input = new Scanner(System.in);
        School school = HMI.creatSchool();
        System.out.println("Welcome to your future in: " + school.getName() +
                ". We are located at " + school.getAddress() +
                ". You can call us at " + school.getPhone() +
                " or contact us via " + school.getEmail());
        String action;

        do {
            System.out.println("\nAvailable commands: addStudent | addTeacher | printAllStudents | printAllTeachers | exit");
            System.out.print("Enter your choice: ");
            action = input.nextLine();  // Always use nextLine()

            switch (action) {
                case "addStudent":
                    HMI.addStudent();
                    break;
                case "addTeacher":
                    HMI.addTeacher();
                    break;
                case "printAllStudents":
                    HMI.printAllStudents();
                    break;
                case "printAllTeachers":
                    HMI.printAllTeachers();
                    break;
                case "exit":
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("❌ Unknown command, try again.");
            }

        } while (!action.equals("exit"));
    }

    private static School creatSchool() {
        School school = new School();
        school.setName("School");
        school.setAddress("Ma");
        school.setPhone("123-456-789");
        school.setEmail("abc@def.com");
        HMI.schoolServices = new SchoolServices(school);
        return school;
    }

    private static void addStudent() {
        Student student = new Student();
        HMI.setDataPerson(student);
        HMI.schoolServices.addStudent(student);
    }

    private static void addTeacher() {
        Teacher teacher = new Teacher();
        HMI.setDataPerson(teacher);
        HMI.schoolServices.addTeacher(teacher);
    }

    public static void printAllStudents() {
        for (Student student : HMI.schoolServices.getSchool().getStudents()) {
            System.out.println(student.getData());
        }
    }

    public static void printAllTeachers() {
        for (Teacher teacher : HMI.schoolServices.getSchool().getTeachers()) {
            System.out.println(teacher.getData());
        }
    }

    public static void setDataPerson(Person p) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter The Name: ");
        p.setName(input.nextLine());

        System.out.print("Enter The Age: ");
        p.setAge(Integer.parseInt(input.nextLine())); // safer than nextInt()

        if (p instanceof Teacher) {
            System.out.print("Enter The Salary: ");
            ((Teacher) p).setSalary(Float.parseFloat(input.nextLine()));
        } else if (p instanceof Student) {
            System.out.print("Enter The Phone: ");
            ((Student) p).setPhone(input.nextLine());
        }
    }
}*/


