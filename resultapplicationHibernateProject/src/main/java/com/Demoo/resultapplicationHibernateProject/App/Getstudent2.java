package com.Demoo.resultapplicationHibernateProject.App;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.Demoo.resultapplicationHibernateProject.entity.Student;

public class Getstudent2 {

	public static void getstudent() {

		SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();

		Session session = factory.openSession();

		Transaction transaction = session.beginTransaction();

		List<Student> studentList = session
				.createNativeQuery("SELECT *FROM Student WHERE (mathmarks + englishmarks + sciencemarks) / 3.0 > 75",
						Student.class)
				.getResultList();

		studentList.stream().forEach(student -> System.out.println(student.toString()));

		transaction.commit();
		session.close();
	}
}
