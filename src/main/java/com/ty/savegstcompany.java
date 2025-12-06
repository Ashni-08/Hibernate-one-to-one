package com.ty;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class savegstcompany {
    public static void main(String[] args) {
      

    
            
            
            EntityManagerFactory  entityManagerFactory =Persistence.createEntityManagerFactory("vikas");
            EntityManager  entityManager =entityManagerFactory.createEntityManager();
            EntityTransaction entityTransaction=entityManager.getTransaction();
             company com=new company();
             
             com.setName("Ashni");
             com.setNoBranch(50);
             com.setNoEmployee(1000);
             com.setLocation("marthandam");
             com.setPhno(3456789);
             
             
             
             gst g=new gst();
            
             g.setGstno("India123");
             g.setState("karanataka");
             g.setCountry("India");
           

             entityTransaction.begin();
             entityManager.persist(com);
             entityManager.persist(g);
             entityTransaction.commit();

             System.out.println("✔ Data saved successfully!");
                 
             
             
             

}
    }