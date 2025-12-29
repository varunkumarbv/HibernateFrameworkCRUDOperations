package com.maven.Hibernet.HibernateCRUDOperations;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        
        System.out.println("Select choices");
        System.out.println("1 Create");
        System.out.println("2 Update");
        System.out.println("3 Read");
        System.out.println("4 Delete");
        int choice = scan.nextInt();
        switch(choice) {
        case 1: System.out.println("Enter name, marks, email");
        		String name = scan.next();
        		int marks = scan.nextInt();
        		String email = scan.next();
        		crud c = new crud();
        		c.create(name, marks, email);
        		break;
        		
        case 2: System.out.println("Enter id for update name marks, email");
        		crud c2 = new crud();
        		c2.update(scan.nextInt(), scan.next(), scan.nextInt(), scan.next());
        		break;
        		
        case 3: System.out.println("Enter id to fetch the data");
        		int id = scan.nextInt();
        		crud c3 = new crud();
        		c3.read(id);
        		break;
        		
        case 4: System.out.println("Enter id to fetch the data");
				int id1 = scan.nextInt();
				crud c4 = new crud();
				c4.delete(id1);
				break;
        default: System.out.println("Invalid input");
        break;
        }
    }
}
