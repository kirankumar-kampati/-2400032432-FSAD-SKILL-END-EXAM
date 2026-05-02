package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Date;

public class ClientDemo {

    public static void main(String[] args) {

        SessionFactory sf = null;
        Session session = null;
        Transaction tx = null;

        try {
            // Load configuration
            sf = new Configuration().configure().buildSessionFactory();
            session = sf.openSession();
            tx = session.beginTransaction();

            // ✅ INSERT
            Service s = new Service();
            s.setName("Cleaning");
            s.setDate(new Date());
            s.setStatus("Pending");

            session.save(s);

            // ✅ HQL UPDATE with named parameters
            String hql = "update Service set name = :name, status = :status where id = :id";

            Query query = session.createQuery(hql);
            query.setParameter("name", "Repair");
            query.setParameter("status", "Completed");
            query.setParameter("id", 1);

            int rows = query.executeUpdate();
            System.out.println("Rows updated: " + rows);

            tx.commit();

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        } finally {
            if (session != null) session.close();
            if (sf != null) sf.close();
        }
    }
}