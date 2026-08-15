package com.Demoo.resultapplicationHibernateProject.App;

import java.util.Scanner;

public class Test {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
	while(true) {
			System.err.println("# WELCOME TO RESULT APPLICATION #");
			System.out.println("select by entering number that which task do you want to perform");
			System.out.println("1 add student");
			System.out.println("2 get all student");
			System.out.println("3 get student by id");
			System.out.println("4 get female students with more than 60 percentage");
			System.out.println("5 get student whose average marks above 75");
			System.out.println("6 update student");
			System.out.println("7 delete the student");
			int val = sc.nextInt();
			sc.nextLine();

			switch (val) {
			case 1: {
				AddStudent.Studentdata();
				break;
			}
			case 2: {
				Getallstudent.getstudent();
				break;
			}
			case 3: {
				GetStudentbyId.Studentbyid();
				break;
			}
			case 4: {
				Getstudent1.getStudent();
				break;
			}
			case 5: {
				Getstudent2.getstudent();
				break;
			}
			case 6: {
				updatestudent.updatest();
				break;
			}
			case 7: {
				Deletestudentdeatils.deletestudent();
				break;
			}
			default :
				System.err.println("Unexpected value: " + val);
			}

		}

	}
}
