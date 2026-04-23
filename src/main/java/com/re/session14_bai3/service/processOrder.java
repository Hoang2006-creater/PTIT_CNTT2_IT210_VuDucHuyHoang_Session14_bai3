package com.re.session14_bai3.service;

import com.re.session14_bai3.model.Product;
import jakarta.persistence.OptimisticLockException;

import org.hibernate.Session;
import org.hibernate.Transaction;

public class processOrder {
    public processOrder(Long productId, int quantity) {
        Session session = HibernateUtils.getSessionFactory().openSession();
        Transaction tx = null;

        try {
            tx = session.beginTransaction();

            Product product = session.get(Product.class, productId);
            if (product == null) {
                throw new Exception("Sản phẩm không tồn tại!");
            }

            if (product.getStock() < quantity) {
                throw new Exception("Kho không đủ hàng!");
            }

            product.setStock(product.getStock() - quantity);
            session.update(product);

            tx.commit();

        } catch (OptimisticLockException ole) {
            if (tx != null) tx.rollback();
            System.out.println("Hệ thống đang bận, vui lòng thử lại sau");
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.out.println("Lỗi: " + e.getMessage());
        } finally {
            session.close();
        }
    }

}
