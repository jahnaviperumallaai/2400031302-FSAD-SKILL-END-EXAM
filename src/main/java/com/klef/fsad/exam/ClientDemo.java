package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Date;
import java.util.Scanner;

public class ClientDemo
{
    public static void main(String[] args)
    {
        SessionFactory sf = new Configuration().configure().buildSessionFactory();
        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Insert");
        System.out.println("2. Update");
        int choice = sc.nextInt();

        if(choice == 1)
        {
            Product p = new Product("Laptop","Dell",new Date(),"Available",50000,10);
            session.save(p);
            System.out.println("Inserted Successfully");
        }
        else if(choice == 2)
        {
            System.out.println("Enter ID:");
            int id = sc.nextInt();

            Product p = session.get(Product.class,id);

            if(p != null)
            {
                p.setName("UpdatedName");
                p.setStatus("OutOfStock");

                session.update(p);
                System.out.println("Updated Successfully");
            }
            else
            {
                System.out.println("Product Not Found");
            }
        }

        tx.commit();
        session.close();
        sf.close();
    }
}