package com.Demoo.resultapplicationHibernateProject.App;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.Demoo.resultapplicationHibernateProject.entity.Student;

public class AddStudent {

	public static void Studentdata() {

		SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();

		Session session = factory.openSession();
		Transaction transaction = session.beginTransaction();

		Scanner sc = new Scanner(System.in);
		
		Student s = new Student();
		
		System.out.println("Enter student id");
		s.setId(sc.nextInt());
		
		System.out.println("Enter firstname");
		s.setFirstname(sc.next());
		
		System.out.println("Enter lastname");
		s.setLastname(sc.next());
		
		System.out.println("Enter Gender");
		s.setGender(sc.next());
		
		System.out.println("Enter Maths mark");
		s.setMathmarks(sc.nextInt());
		
		System.out.println("Enter English Mark");
		s.setEnglishmarks(sc.nextInt());
		
		System.out.println("Enter Science mark");
		s.setSciencemarks(sc.nextInt());
		
		System.out.println("percentage will be automatically calculated");
		s.calculatePercentage();
		
		
		session.persist(s);
		transaction.commit();
		session.close();
		

	}

}
