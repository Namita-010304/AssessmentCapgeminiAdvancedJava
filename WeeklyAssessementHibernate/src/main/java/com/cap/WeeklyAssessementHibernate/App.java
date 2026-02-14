package com.cap.WeeklyAssessementHibernate;

import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;
import java.util.Scanner;

public class App {
  public static void main(String[] args) 
  {

        Scanner sc = new Scanner(System.in);

        while (true) 
        {
            System.out.println("\n1. Add Menu Item");
            System.out.println("2. View All Items");
            System.out.println("3. Update Price");
            System.out.println("4. Delete Item");
            System.out.println("5. Exit");

            int choice = sc.nextInt();

            Session session =HibernateUtil.getSessionFactory().openSession();
            Transaction tx = session.beginTransaction();

            switch (choice) 
            {
                case 1:
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Price: ");
                    double price = sc.nextDouble();
                    sc.nextLine();

                    System.out.print("Enter Category: ");
                    String category = sc.nextLine();

                    System.out.print("Available (true/false): ");
                    boolean available = sc.nextBoolean();

                    MenuItem item =  new MenuItem(name, price,category, available);

                    session.persist(item);
                    System.out.println("Item Added!");
                    break;

                case 2:
                    List<MenuItem> items = session.createQuery("from MenuItem",MenuItem.class).list();

                    for (MenuItem m : items) 
                    {
                        System.out.println( m.getId() + " | "+ m.getName() + " | "
                                + m.getPrice() + " | " + m.getCategory() + " | "
                                + m.isAvailable() );
                    }
                    break;

                case 3:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();

                    System.out.print("New Price: ");
                    double newPrice = sc.nextDouble();

                    MenuItem updateItem =
                            session.get(MenuItem.class, id);

                    if (updateItem != null) {
                        updateItem.setPrice(newPrice);
                        System.out.println("Price Updated!");
                    } else {
                        System.out.println("Item Not Found!");
                    }
                    break;

                case 4:
                    System.out.print("Enter ID: ");
                    int deleteId = sc.nextInt();

                    MenuItem deleteItem =
                            session.get(MenuItem.class, deleteId);

                    if (deleteItem != null) {
                        session.remove(deleteItem);
                        System.out.println("Item Deleted!");
                    } else {
                        System.out.println("Item Not Found!");
                    }
                    break;

                case 5:
                    tx.commit();
                    session.close();
                    HibernateUtil.getSessionFactory().close();
                    System.exit(0);
            }

            tx.commit();
            session.close();
        
       
        }
    }
}
