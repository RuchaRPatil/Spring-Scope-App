package com.cjc.app;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.cjc.model.Employee;
import com.cjc.model.Student;

public class Test {

	public static void main(String[] args) {
		
		ApplicationContext ap = new ClassPathXmlApplicationContext("bean.xml");
			Student stu1= (Student) ap.getBean("stu");
			Student stu2= (Student) ap.getBean("stu");
			Student stu3= (Student) ap.getBean("stu");
			
			
			System.out.println(stu1.hashCode() );
			System.out.println(stu2.hashCode() );
			System.out.println(stu3.hashCode() );
			
			System.out.println("     ");
			
			Employee emp1= (Employee) ap.getBean("emp");
			Employee emp2= (Employee) ap.getBean("emp");
			
			System.out.println(emp1.hashCode());
			System.out.println(emp2.hashCode());
	}
	
	

}
