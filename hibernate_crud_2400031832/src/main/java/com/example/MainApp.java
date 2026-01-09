
package com.example;

import org.hibernate.Session;
import org.hibernate.Transaction;
import com.example.model.Product;
import com.example.util.HibernateUtil;

public class MainApp {
    public static void main(String[] args){
        Session session = HibernateUtil.getSessionFactory().openSession();

        Transaction tx = session.beginTransaction();

        Product p1 = new Product("Laptop","Dell i7",70000,10);
        Product p2 = new Product("Mouse","Wireless Mouse",1200,50);

        session.persist(p1);
        session.persist(p2);

        tx.commit();

        Product found = session.get(Product.class, 1L);
        System.out.println("Retrieved: "+found.getName());

        Transaction tx2 = session.beginTransaction();
        found.setPrice(72000);
        session.merge(found);
        tx2.commit();

        Transaction tx3 = session.beginTransaction();
        Product del = session.get(Product.class, 2L);
        session.remove(del);
        tx3.commit();

        session.close();
    }
}
