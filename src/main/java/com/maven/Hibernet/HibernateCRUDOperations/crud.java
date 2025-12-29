package com.maven.Hibernet.HibernateCRUDOperations;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class crud {
	int id;
	String name;
	int marks;
	String email;
	public crud() {
		super();
	}
	public crud(int id, String name, int marks, String email) {
		super();
		this.id = id;
		this.name = name;
		this.marks = marks;
		this.email = email;
	}
	public crud(String name, int marks, String email) {
		super();
		this.name = name;
		this.marks = marks;
		this.email = email;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getMarks() {
		return marks;
	}
	public void setMarks(int marks) {
		this.marks = marks;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	
	public void create(student2 obj) {
		Configuration configuration = new Configuration();
        configuration.configure("hibernate.cfg.xml");
        
        SessionFactory factory = configuration.buildSessionFactory();
        
        Session session = factory.openSession();
        
        Transaction transaction = session.beginTransaction();
        
        session.save(obj);
        
        transaction.commit();
        
        session.close();
        
        factory.close();
	}
	
	public void create(String name, int marks, String email) {
		student2 s = new student2(name, marks, email);
		Configuration configuration = new Configuration();
        configuration.configure("hibernate.cfg.xml");
        
        SessionFactory factory = configuration.buildSessionFactory();
        
        Session session = factory.openSession();
        
        Transaction transaction = session.beginTransaction();
        
        session.save(s);
        
        transaction.commit();
        
        session.close();
        
        factory.close();
	}
	public void update(int id,String name, int marks, String email) {
		
		Configuration configuration = new Configuration();
        configuration.configure("hibernate.cfg.xml");
        
        SessionFactory factory = configuration.buildSessionFactory();
        
        Session session = factory.openSession();
        
        Transaction transaction = session.beginTransaction();
        
        student2 student= session.get(student2.class, id);
        student.setName(name);
        student.setEmail(email);
        student.setMarks(marks);
        
        
        session.update(student);
        
        transaction.commit();
        
        session.close();
        
        factory.close();
	}
	
	public void read(int id) {
		
		Configuration configuration = new Configuration();
        configuration.configure("hibernate.cfg.xml");
        
        SessionFactory factory = configuration.buildSessionFactory();
        
        Session session = factory.openSession();
        
        Transaction transaction = session.beginTransaction();
        
        student2 student= session.get(student2.class, id);
        System.out.println(student.name);
        
        transaction.commit();
        
        session.close();
        
        factory.close();
	
}
public void delete(int id) {
		
		Configuration configuration = new Configuration();
        configuration.configure("hibernate.cfg.xml");
        
        SessionFactory factory = configuration.buildSessionFactory();
        
        Session session = factory.openSession();
        
        Transaction transaction = session.beginTransaction();
        
        student2 s = session.get(student2.class, id);
        if (s!=null) {
        	session.remove(s);
        	System.out.println("Deleted");
        } else {
        	System.out.println("Id not present");
        }
        
        transaction.commit();
        
        session.close();
        
        factory.close();
	
}
	
	
}
