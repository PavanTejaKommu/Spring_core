package com.coders.App;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.student.Student;

/**
 * Hello world!
 *
 */
public class App {

	public static void main(String[] args) {
		System.out.println("Hello World!");


			ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("com/configuration/config.xml");
			System.out.println("Ioc created ");
			Student stu = context.getBean(Student.class);
			System.out.println(stu); 
			context.close();
			  
			

//		System.out.println("Ioc conatiner created ");
//		Student student = context.getBean(Student.class);
//		System.out.println("Student object Created ");
//		context.close();
		// context.close();
	}
}
