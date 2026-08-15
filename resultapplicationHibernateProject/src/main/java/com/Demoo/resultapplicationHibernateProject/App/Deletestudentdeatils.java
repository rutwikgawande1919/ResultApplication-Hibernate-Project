package com.Demoo.resultapplicationHibernateProject.App;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.Demoo.resultapplicationHibernateProject.entity.Student;

public class Deletestudentdeatils {

	public static void deletestudent() {
		SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();

		Session session = factory.openSession();
		Transaction transaction = session.beginTransaction();

		Scanner sc = new Scanner(System.in);
		System.out.println("select the studentid name which you want to delete");
		int id = sc.nextInt();
		Student student = session.find(Student.class, id);
		session.remove(student);

		System.out.println("show deleted student data");
		System.out.println(student.toString());

		transaction.commit();
		session.close();
	}
}
