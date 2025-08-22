package com.flm;

import org.hibernate.Session;
import org.hibernate.cfg.Configuration;

public class App 
{
    public static void main( String[] args ){
        System.out.println( "Welcome to Hibernate" );
                   
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        cfg.addAnnotatedClass(Student.class);
        
        org.hibernate.SessionFactory sessionFactoryObject = cfg.buildSessionFactory();
        Session session = sessionFactoryObject.openSession();
        session.beginTransaction();
        
        Student studentObject = new Student();
        studentObject.setId(1300);
        studentObject.setName("ajay");
        studentObject.setQualification("B.tech");
           
        Student studentData = session.get(Student.class, 100);
        System.out.println(studentData);
        session.save(studentObject);
        session.getTransaction().commit();
        System.out.println("Hibernate success");
        
    }
}