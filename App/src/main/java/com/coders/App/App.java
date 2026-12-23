package com.coders.App;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.location.Location;
import com.student.Student;

/**
 * Hello world!
 *
 */
public class App {

	public static void main(String[] args) {
		System.out.println("Hello World!");

		
		
	  ApplicationContext context =  new 	AnnotationConfigApplicationContext("com.coders.App");
	  System.out.println("Container created");
	  Location l = context.getBean(Location.class);
	  System.out.println("Object created"); 
	  
	  System.out.println(l);
	  
	  
		

//			ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("com/configuration/config.xml");
//			System.out.println("Ioc created ");
//			Student stu = context.getBean(Student.class);
//			System.out.println(stu); 
//			context.close();
			  
			

//		System.out.println("Ioc conatiner created ");
//		Student student = context.getBean(Student.class);
//		System.out.println("Student object Created ");
//		context.close();
		// context.close();
			
	}
}
