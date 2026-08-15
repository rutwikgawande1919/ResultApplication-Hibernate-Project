package com.Demoo.resultapplicationHibernateProject.App;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.Demoo.resultapplicationHibernateProject.entity.Student;

public class updatestudent {

	public static void updatest() {

		SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();

		Session session = factory.openSession();
		Transaction transaction = session.beginTransaction();
		Scanner sc = new Scanner(System.in);
		System.out.println("enter id to get student");
		int id = sc.nextInt();

		Student student = session.find(Student.class, id);

		if (student == null) {
			System.out.println("student not found");
		} else {
			System.out.println("current details");
			System.out.println(student.toString());

			System.out.println("enter name to update");
			student.setFirstname(sc.next());

			System.out.println("enter last name to update");
			student.setLastname(sc.next());

			System.out.println("enter gender to update");
			student.setGender(sc.next());

			System.out.println("enter maths marks to update");
			student.setMathmarks(sc.nextInt());

			System.out.println("enter English marks to update");
			student.setEnglishmarks(sc.nextInt());

			System.out.println("enter Science marks to update");
			student.setSciencemarks(sc.nextInt());

			student.calculatePercentage();

			transaction.commit();

			System.out.println("Student update successfullt!");
			System.out.println(student);
		}
       
		session.close();
		

	}
}
