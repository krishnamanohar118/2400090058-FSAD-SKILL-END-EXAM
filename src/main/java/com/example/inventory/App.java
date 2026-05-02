package com.example.inventory;

import com.example.inventory.entity.Inventory;
import com.example.inventory.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.time.LocalDate;

public class App {

    public static void main(String[] args) {
        Inventory inventoryItem = new Inventory(
                "Laptop",
                "15-inch laptop with 16GB RAM and 512GB SSD",
                LocalDate.now(),
                "AVAILABLE",
                10,
                "Electronics"
        );

        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.persist(inventoryItem);
            transaction.commit();
            System.out.println("Inserted inventory item with id = " + inventoryItem.getId());
        } catch (Exception ex) {
            if (transaction != null) {
                transaction.rollback();
            }
            ex.printStackTrace();
        } finally {
            HibernateUtil.shutdown();
        }
    }
}
