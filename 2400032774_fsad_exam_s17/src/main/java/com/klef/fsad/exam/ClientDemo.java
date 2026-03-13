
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
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        // Insert Operation
        Product p = new Product();
        p.setName("Laptop");
        p.setDescription("Dell Gaming Laptop");
        p.setStatus("Available");
        p.setDate(new Date());

        session.save(p);
        System.out.println("Product Inserted Successfully");

        // Update Operation
        Product product = session.get(Product.class, 1);

        if(product != null)
        {
            product.setName("Updated Laptop");
            product.setStatus("Out of Stock");
            session.update(product);

            System.out.println("Product Updated Successfully");
        }

        tx.commit();
        session.close();
        sf.close();
    }
}
