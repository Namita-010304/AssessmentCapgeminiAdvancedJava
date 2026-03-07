package com.cap.HibernateMappingsAssessment;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App {

    private static SessionFactory factory;

    public static void main(String[] args) {

        factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .buildSessionFactory();

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== UNIVERSITY MANAGEMENT SYSTEM =====");
            System.out.println("1. Create Department");
            System.out.println("2. Add Student");
            System.out.println("3. Create Course");
            System.out.println("4. Enroll Student in Course");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    createDepartment(sc);
                    break;

                case 2:
                    addStudent(sc);
                    break;

                case 3:
                    createCourse(sc);
                    break;

                case 4:
                    enrollStudent(sc);
                    break;

                case 5:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        factory.close();
        sc.close();
    }

    // 1️⃣ Create Department
    private static void createDepartment(Scanner sc) {

        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        System.out.print("Enter Department Name: ");
        sc.nextLine();
        String name = sc.nextLine();

        Department dept = new Department();
        dept.setName(name);

        session.persist(dept);

        tx.commit();
        session.close();

        System.out.println("Department Created!");
    }

    // 2️⃣ Add Student
    private static void addStudent(Scanner sc) {

        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        System.out.print("Enter Student Name: ");
        sc.nextLine();
        String name = sc.nextLine();

        System.out.print("Enter Department ID: ");
        int deptId = sc.nextInt();

        Department dept = session.get(Department.class, deptId);

        if (dept == null) {
            System.out.println("Department not found!");
            return;
        }

        Student student = new Student();
        student.setName(name);
        student.setDepartment(dept);

        // Create ID Card automatically
        IDCard card = new IDCard();
        card.setCardNumber("CARD" + System.currentTimeMillis());
        student.setIdCard(card);

        session.persist(student);

        tx.commit();
        session.close();

        System.out.println("Student Added Successfully!");
    }

    // 3️⃣ Create Course
    private static void createCourse(Scanner sc) {

        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        System.out.print("Enter Course Name: ");
        sc.nextLine();
        String name = sc.nextLine();

        Course course = new Course();
        course.setCourseName(name);

        session.persist(course);

        tx.commit();
        session.close();

        System.out.println("Course Created!");
    }

    // 4️⃣ Enroll Student in Course
    private static void enrollStudent(Scanner sc) {

        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        System.out.print("Enter Student ID: ");
        int studentId = sc.nextInt();

        System.out.print("Enter Course ID: ");
        int courseId = sc.nextInt();

        Student student = session.get(Student.class, studentId);
        Course course = session.get(Course.class, courseId);

        if (student == null || course == null) {
            System.out.println("Invalid Student or Course ID!");
            return;
        }

        student.getCourses().add(course);

        tx.commit();
        session.close();

        System.out.println("Enrollment Successful!");
    }
}