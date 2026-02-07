package com.learn.hibernate.hibernateproject2;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App 
{
    public static void main( String[] args )
    {
        Configuration cfg = new Configuration().configure("hibernate.cfg.xml");
        SessionFactory factory = cfg.buildSessionFactory();
        
        Scanner scan = new Scanner(System.in);
        
        System.out.println("Choose option:");
        System.out.println("1 to Insert");
        System.out.println("2 to Fetch");
        System.out.println("3 to Update");
        System.out.println("4 to Delete");
        
        int choice = scan.nextInt();
        
        
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();
    	
    	
    	switch(choice) {
    	case 1:                                                               //Insert
    		System.out.println("Enter employee Name, salary and team:");
    		String name = scan.next();
    		int salary = scan.nextInt();
    		String team = scan.next();
    		MyEmployee emp = new MyEmployee(name, salary, team);
    		session.persist(emp);
    		System.out.println("Employee inserted successfully");
    		break;
    		
    	case 2:                                                               //Fetch
    		System.out.println("Enter employee ID to fetch:");
    		int fetchId = scan.nextInt();
    		MyEmployee FetchedEmp = session.get(MyEmployee.class, fetchId);                     //get(classname.class, variable)
    		if(FetchedEmp != null) {
    			System.out.println("Fetched Employee: " + FetchedEmp);
    		}else {
    			System.out.println("No employee found with ID: " + fetchId);
    		}
    		break;
    		
    	case 3:                                                              //Update
    		System.out.println("Enter employee ID to update");
    		int updateId = scan.nextInt();
    		MyEmployee updateEmp = session.get(MyEmployee.class, updateId);
    		if(updateEmp != null) {
    			System.out.println("Enter new name, salary, team:");
    			updateEmp.setEmployeeName(scan.next());                     //setEmployeeName()  -> a setter method in the Entity class we created
    			updateEmp.setEmployeeSalary(scan.nextInt());
    			updateEmp.setEmployeeTeam(scan.next());
    			session.merge(updateEmp);                   //Update method... merge()
    			System.out.println("Employee updated successfully");
    		} else {
    			System.out.println("No employee ID found of :"+updateId);
    		}
    		break;
    		
    	case 4:                                                                    //delete
    		System.out.println("Enter employee ID to delete");
    		int deleteId = scan.nextInt();
    		MyEmployee deleteEmp = session.get(MyEmployee.class, deleteId);
    		if(deleteEmp != null) {
    			session.remove(deleteEmp);                  //Delete method... remove()
    			System.out.println("Employee deleted successfully");
    		} else {
    			System.out.println("No employee found with ID: " + deleteId);
    		}
    		break;
    		
    	default: System.out.println("Invalid input");
    		
    	}
    	
    	
    	tx.commit();
    	System.out.println("Object is saved");
    	
    	factory.close();
    	session.close();
   
    }
}
