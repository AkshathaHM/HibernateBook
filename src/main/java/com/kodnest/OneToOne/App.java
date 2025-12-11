package com.kodnest.OneToOne;

import java.util.Scanner;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        System.out.println("Enter Author Name:");
        String aName = scan.nextLine();

        System.out.println("Enter Author Gender:");
        String gender = scan.nextLine();

        System.out.println("Enter Author Age:");
        int age = scan.nextInt();
        scan.nextLine(); // consume newline

        System.out.println("Enter Author Address:");
        String address = scan.nextLine();

        System.out.println("Enter Book Name:");
        String bName = scan.nextLine();

        System.out.println("Enter Book Price:");
        int price = scan.nextInt();

        System.out.println("Enter Number of Pages:");
        int pages = scan.nextInt();

        // -------- Hibernate Steps --------

        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory factory = cfg.buildSessionFactory();
        Session session = factory.openSession();
        Transaction transaction = session.beginTransaction();

        // Create Author
        Author author = new Author();
        author.setName(aName);
        author.setGender(gender);
        author.setAge(age);
        author.setAddress(address);

        // Create Book
        Book book = new Book();
        book.setName(bName);
        book.setPrice(price);
        book.setNoOfPages(pages);

        // Set One-to-One Mapping
        book.setAuthor(author);

        // Persist
        session.persist(author);
        session.persist(book);

        transaction.commit();
        session.close();
        factory.close();
        scan.close();

        System.out.println("✔ Book & Author Saved Successfully!");
    }
}
