package com.inventory.main;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import com.inventory.entity.Product;
import com.inventory.util.HibernateUtil;

public class HQLApp {

    public static void main(String[] args) {

        Session session = HibernateUtil.getFactory().openSession();

        // 1. Sort by price ASC
        System.out.println("Price ASC:");
        session.createQuery("FROM Product ORDER BY price ASC", Product.class)
                .list().forEach(System.out::println);

        // 2. Sort by price DESC
        System.out.println("Price DESC:");
        session.createQuery("FROM Product ORDER BY price DESC", Product.class)
                .list().forEach(System.out::println);

        // 3. Sort by quantity DESC
        System.out.println("Quantity DESC:");
        session.createQuery("FROM Product ORDER BY quantity DESC", Product.class)
                .list().forEach(System.out::println);

        // 4. Pagination (first 3)
        Query<Product> q1 = session.createQuery("FROM Product", Product.class);
        q1.setFirstResult(0);
        q1.setMaxResults(3);
        System.out.println("First 3:");
        q1.list().forEach(System.out::println);

        // 5. Next 3
        Query<Product> q2 = session.createQuery("FROM Product", Product.class);
        q2.setFirstResult(3);
        q2.setMaxResults(3);
        System.out.println("Next 3:");
        q2.list().forEach(System.out::println);

        // 6. Count total
        System.out.println("Total Products: " +
                session.createQuery("SELECT COUNT(*) FROM Product").uniqueResult());

        // 7. Count where quantity > 0
        System.out.println("Available Products: " +
                session.createQuery("SELECT COUNT(*) FROM Product WHERE quantity > 0").uniqueResult());

        // 8. Group by description
        List<Object[]> list = session.createQuery(
                "SELECT description, COUNT(*) FROM Product GROUP BY description").list();

        System.out.println("Group By Description:");
        for (Object[] row : list) {
            System.out.println(row[0] + " -> " + row[1]);
        }

        // 9. Min and Max price
        Object[] result = (Object[]) session.createQuery(
                "SELECT MIN(price), MAX(price) FROM Product").uniqueResult();

        System.out.println("Min Price: " + result[0]);
        System.out.println("Max Price: " + result[1]);

        // 10. Price range
        System.out.println("Price between 1000 and 30000:");
        session.createQuery("FROM Product WHERE price BETWEEN 1000 AND 30000", Product.class)
                .list().forEach(System.out::println);

        // 11. LIKE queries
        System.out.println("Names starting with M:");
        session.createQuery("FROM Product WHERE name LIKE 'M%'", Product.class)
                .list().forEach(System.out::println);

        System.out.println("Names ending with e:");
        session.createQuery("FROM Product WHERE name LIKE '%e'", Product.class)
                .list().forEach(System.out::println);

        System.out.println("Names containing 'a':");
        session.createQuery("FROM Product WHERE name LIKE '%a%'", Product.class)
                .list().forEach(System.out::println);

        session.close();
    }
}