package main;

import classes.Student;
import classes.Teacher;

public class Main {
    public static void main(String[] args) {

        Student student = new Student();

        student.setId(-5);
        student.setName("ss");
        student.setAge(-2.5F);
//        student.id =  -5;
//        student.name = "ss";
//        student.age = -2.5F;

        student.print();

//        Student student = new Student();
//        student.id = 1;
//        student.name = "ahmed";
//        student.age = 15.5F;
//
//        student.print();


        /*
        *
        *     Teacher teacher1 = new Teacher();
        teacher1.printData();


        System.out.println("---------");

        Teacher teacher2 = new Teacher();
        teacher2.printData();

        * */
    }
}
