package com.coders.Spring_Project_1;

import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );
//        System.out.println(
//        	    App.class.getClassLoader().getResource("configData.xml")
//        	);
        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("configData.xml");
        
        
//      Student student = (Student) context.getBean("com.coders.Spring_Project_1.Student");
      //getting student object
      
      Student student = (Student)context.getBean("adress");
      
      System.out.println( "Id : "+  student.getId());
      System.out.println(student.getName());
      System.out.println(student.getAdress());
      
      Adress adress = (Adress)context.getBean("adress");
      System.out.println(adress.getPincode());
     
      context.close();
    }
}
