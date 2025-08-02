package com;

import java.util.List;
import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.Query;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("singleton")
public class Product_DAO {

    @Autowired
    private EntityManager em;

    Scanner sc = new Scanner(System.in);

    public Product saveProduct(Product p) {
        EntityTransaction et = em.getTransaction();
        et.begin();
        em.persist(p);
        et.commit();
        return p;
    }

    public List<Product> getAllProducts() {
        String jpql = "SELECT p FROM Product p";
        Query query = em.createQuery(jpql);
        List<Product> list = query.getResultList();
        list.forEach(System.out::println);
        return list;
    }

    public Product removeProductById(int id) {
        EntityTransaction et = em.getTransaction();
        et.begin();
        Product product = em.find(Product.class, id);
        if (product != null) {
            em.remove(product);
        }
        et.commit();
        return product;
    }

    public Product updateProductById(int id, Product updatedProduct) {
        EntityTransaction et = em.getTransaction();
        et.begin();
        Product existingProduct = em.find(Product.class, id);
        if (existingProduct != null) {
            existingProduct.setName(updatedProduct.getName());
            existingProduct.setPrice(updatedProduct.getPrice());
            em.merge(existingProduct);
        }
        et.commit();
        return existingProduct;
    }
}
