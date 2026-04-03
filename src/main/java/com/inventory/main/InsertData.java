package com.inventory.main;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.inventory.entity.Product;
import com.inventory.util.HibernateUtil;

public class InsertData {

    public static void main(String[] args) {

        Session session = HibernateUtil.getFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.save(new Product("Laptop","Electronics",70000,5));
        session.save(new Product("Mobile","Electronics",20000,10));
        session.save(new Product("Chair","Furniture",1500,20));
        session.save(new Product("Table","Furniture",5000,8));
        session.save(new Product("Watch","Accessories",3000,15));
        session.save(new Product("Fan","Electronics",2500,12));

        tx.commit();
        session.close();

        System.out.println("Data Inserted Successfully!");
    }
}