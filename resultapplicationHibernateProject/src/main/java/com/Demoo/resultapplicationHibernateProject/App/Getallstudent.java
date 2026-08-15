package com.Demoo.resultapplicationHibernateProject.App;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.Demoo.resultapplicationHibernateProject.entity.Student;

public class Getallstudent {

	public static void getstudent() {

		SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();

		Session session = factory.openSession();
		Transaction transaction = session.beginTransaction();

		List<Student> studentList = session.createNativeQuery("select * from Student", Student.class).getResultList();
		//studentList.stream().forEach(student -> System.out.println(student));
		studentList.stream().forEach(student -> {
		    System.out.println(student);
		    System.out.println("------------------------");
		});
		
		transaction.commit();
		session.close();

	}

}
