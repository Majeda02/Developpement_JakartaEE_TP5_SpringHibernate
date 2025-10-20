package test;

import dao.IDao;
import entities.Product;
import entities.Category;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import util.HibernateConfig;


public class Presentation2 {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(HibernateConfig.class);

        IDao<Product> productDao =  context.getBean("productDaoImpl", IDao.class);
        IDao<Category> categoryDao = context.getBean("categoryDaoImpl",IDao.class);

        Category c = new Category();
        c.setName("Informatique");
        categoryDao.create(c);
        System.out.println("Catégorie sauvegardée : " + c.getName());

        Product p1 = new Product();
        p1.setName("Produit 1");
        p1.setPrice(100.0);
        p1.setCategory(c);
        productDao.create(p1);

        System.out.println("Produit sauvegardé : " + p1.getName()+ " dans la catégorie " +c.getName());

        Product p2 = new Product();
        p2.setName("Produit 2");
        p2.setPrice(500.0);
        p2.setCategory(c);
        productDao.create(p2);
        System.out.println("Produit sauvegardé : " + p2.getName() + " dans la catégorie " +c.getName());

        System.out.println("La liste des produits de catégorie informatique :" + c.getProducts());

    }
}