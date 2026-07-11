package com.aman.studentmanagement;

import java.util.Scanner;

public class StudentManagementSystem {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        Student[] students = new Student[100];
        int count = 0;

        while(true) {
            // Menu Details
            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Search Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            int choice = in.nextInt();
            in.nextLine();

            switch (choice){
                case 1 :
                    //  Check if the student array has reached its maximum capacity
                    if (count == students.length) {
                        System.out.println("Student list is full!");
                        break;
                    }
                    // Taking input from users
                    System.out.print("Enter Name: ");
                    String name = in.nextLine();

                    System.out.print("Enter Id: ");
                    int id = in.nextInt();

                    // Check if the entered ID already exists
                    boolean idExists = false;

                    for (int i = 0; i < count; i++) {
                        if (students[i].id == id) {
                            idExists = true;
                            break;
                        }
                    }

                    System.out.print("Enter Age: ");
                    int age = in.nextInt();

                    in.nextLine();

                    System.out.print("Enter Course: ");
                    String course = in.nextLine();

                    Student s = new Student(name, id, age, course);

                    students[count] = s;
                    count++;

                    if (idExists) {
                        System.out.println("Student ID already exists!");
                        break;
                    }

                    System.out.println("Student Added Successfully!");
                    break;
                case 2 :
                    if(count == 0) {
                    System.out.println("No Students Available!");
                } else {
                     for(int i = 0; i < count; i++){
                         students[i].display();
                     }
                }
                    System.out.println();
                    break;
                case 3 :
                    System.out.print("Enter Student Id:");
                    int searchId = in.nextInt();

                    boolean found = false;
                    for(int i = 0; i < count; i++){
                        if(students[i].id == searchId){
                           students[i].display();
                           found = true;
                           break;
                        }
                    }
                    if(!found){
                        System.out.println("No Students Available");
                    }
                    break;
                case 4 :
                    System.out.print("Enter Student ID To Delete:");
                    int deleteId = in.nextInt();

                    boolean foundDelete = false;
                    for(int i = 0; i < count; i++){
                        if(students[i].id == deleteId){
                            //  Shift remaining students one position to the left
                            for(int j = i; j < count - 1; j++){
                                students[j] = students[j+1];
                            }
                            students[count - 1] = null;
                            count--;

                            foundDelete = true;
                            System.out.println("Student Deleted Successfully");
                            break;
                        }
                    }
                    if(!foundDelete){
                        System.out.println("No Students Available");
                    }
                    break;
                case 5 :
                    System.out.println("Thank You!");
                    return;
                default:
                    System.out.println("Invalid Input!");


            }
        }
    }
}

class Student {

    String name;
    int id;
    int age;
    String course;

    // Parametrize Constructor
    Student(String name, int id, int age, String course){
        this.name = name;
        this.id = id;
        this.age = age;
        this.course = course;
    }

    void display(){
        System.out.println("NAME:" + name);
        System.out.println("ID:" + id);
        System.out.println("AGE:" + age);
        System.out.println("COURSE:" + course);
    }

}
