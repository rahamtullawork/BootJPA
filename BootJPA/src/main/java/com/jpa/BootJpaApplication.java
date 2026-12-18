package com.jpa;

import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class BootJpaApplication {

	public static void main(String[] args) {
		ApplicationContext context = null;
		context = SpringApplication.run(BootJpaApplication.class, args);

		StudentRepository repository = context.getBean(StudentRepository.class);

//		Student obj = new Student();
//		obj.setName("DR. Doom");
//		obj.setEmail("doomsday@gmail.com");
//		obj.setPassword("Revenge@18");
//		obj.setCgpa(7.8);
//		
//		repository.save(obj);

//		List<Student> stuList = repository.findAll();
//		
//		for(Student stu : stuList) {
//			System.out.println(stu);
//		}

//		Student obj = repository.findById(52).orElse(new Student());
//		
//		if(obj.getId() != 0) {
//			System.out.println(obj);
//		}else {
//			System.out.println("Student not found..........");
//		}
		
//		int id = 52;
//
//		Student obj = repository.findById(id).orElse(new Student());
//		
//		if (obj.getId() != 0) {
//			repository.deleteById(id);
//			System.out.println("Student deleted............");
//		} else {
//			System.out.println("Student not found..........");
//		}
		
//		Student obj = repository.findById(402).orElse(new Student());
//		
//		if (obj.getId() != 0) {
//			obj.setPassword("KillDoom@1");
//			System.out.println("Student updated............");
//		} else {
//			System.out.println("Student not found..........");
//		}
		
		Student obj = repository.findByEmailAndPassword("rahamtulla@gmail.com","raham@123").orElse(new Student());
		
		if (obj.getId() != 0) {
			System.out.println(obj);
			System.out.println("Student found............");
		} else {
			System.out.println("Invalid email / password ..........");
		}
		
		

	}

}
