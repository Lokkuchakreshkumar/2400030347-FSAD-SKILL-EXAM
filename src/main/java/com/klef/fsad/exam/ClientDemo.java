package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .buildSessionFactory();

        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        // INSERT
        CustomerAccount acc = new CustomerAccount(
                "Chakresh",
                "Savings Account",
                "Active",
                new Date()
        );

        session.save(acc);

        tx.commit();
        session.close();

        System.out.println("Record Inserted");

        // UPDATE
        Session session2 = factory.openSession();
        Transaction tx2 = session2.beginTransaction();

        CustomerAccount obj = session2.get(CustomerAccount.class, 1);

        if(obj != null)
        {
            obj.setName("Updated Name");
            obj.setStatus("Inactive");

            session2.update(obj);
        }

        tx2.commit();
        session2.close();

        System.out.println("Record Updated");

        factory.close();
    }
}