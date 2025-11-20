package com.myprojects.sms;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.myprojects.sms.entity.Student;
import com.myprojects.sms.repository.StudentRepository;

@SpringBootApplication
public class StudentManagementSystem1Application implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(com.myprojects.sms.StudentManagementSystem1Application.class, args);
	}
	
	@Autowired
	private StudentRepository studentRepository;
	
	@Override
	public void run(String...args ) throws Exception{
		
		/*Student student1 = new Student("Rashmika","Gaddam","rashmika0803@gmail.com");
	    studentRepository.save(student1);
		
		Student student2 = new Student("Sanjay","Katta","Sanjay2505@gmail.com");
		studentRepository.save(student2);
		
		Student student3 = new Student("Ramya","Gaddam","Ramya1303@gmail.com");
		studentRepository.save(student3);*/

   }
}