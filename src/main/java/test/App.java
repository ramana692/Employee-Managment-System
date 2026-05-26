package test;

import java.util.Scanner;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App {
    public static void main(String[] args) {
        // Load Hibernate configuration
        SessionFactory factory = new Configuration()
                                    .configure("hibernate.cfg.xml")
                                    .buildSessionFactory();

        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        Scanner sc = new Scanner(System.in);
        String choice;

        do {
            System.out.print("Enter Employee ID: ");
            int id = sc.nextInt();
            sc.nextLine(); // consume newline

            System.out.print("Enter Employee Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Department: ");
            String dept = sc.nextLine();

            System.out.print("Enter Salary: ");
            double salary = sc.nextDouble();

            // Create employee object
            Employee emp = new Employee(id, name, dept, salary);

            // Save to DB
            session.save(emp);
            System.out.println("✅ Employee saved: " + emp);

            sc.nextLine(); // consume newline
            System.out.print("Do you want to add another employee? (yes/no): ");
            choice = sc.nextLine();

        } while (choice.equalsIgnoreCase("yes"));

        tx.commit();
        session.close();
        factory.close();
        sc.close();

        System.out.println("\nAll employees saved successfully!");
    }
}
