package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Student {
	Laptop ref;
	
	public void show() {
		System.out.println("Student is studying");
	}
	
	public void useLaptop() {
		ref.work();
	}

	@Autowired
	public Student(Laptop ref) {
		this.ref = ref;
	}
	
	
	
}
