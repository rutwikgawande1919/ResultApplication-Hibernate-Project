package com.Demoo.resultapplicationHibernateProject.App;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.Demoo.resultapplicationHibernateProject.entity.Student;

public class GetStudentbyId {
	public static void Studentbyid() {

		SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();

		Session session = factory.openSession();
		Transaction transaction = session.beginTransaction();
		Scanner sc = new Scanner(System.in);
		System.out.println("enter id to get student");
		int id = sc.nextInt();

		Student st = session.find(Student.class, id);
		System.out.println(st.toString());
		System.out.println("------------------------");

		transaction.commit();
		session.close();
	}

}
