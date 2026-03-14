package com.inventory.demo;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;

import com.inventory.entity.Product;
import com.inventory.util.HibernateUtil;
import com.inventory.loader.ProductDataLoader;

public class HQLDemo {

    public static void main(String[] args) {

        SessionFactory factory = HibernateUtil.getSessionFactory();
        Session session = factory.openSession();

        // load sample products
        ProductDataLoader.loadSampleProducts(session);

        // HQL Query Example
        String hql = "FROM Product p ORDER BY p.price ASC";
        Query<Product> query = session.createQuery(hql, Product.class);

        List<Product> products = query.list();

        System.out.println("Products sorted by price:");

        for(Product p : products){
            System.out.println(p.getName()+" - "+p.getPrice());
        }

        session.close();
        factory.close();
    }
}