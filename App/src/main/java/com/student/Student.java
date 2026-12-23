package com.student;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.addres.Adress;
@Component
public class Student {
	
	int id;
	String name;
	int marks;
	@Autowired
	Adress add;
	
	
//	public Student(Adress add) {
//		super();
//		this.add = add;
//	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getMarks() {
		return marks;
	}
	public void setMarks(int marks) {
		this.marks = marks;
	}
	public Adress getAdd() {
		return add;
	}
	public void setAdd(Adress add) {
		this.add = add;
	}
	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", marks=" + marks + ", add=" + add + "]";
	}
	
	
	

}
