package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Student;
import com.example.demo.repository.StudentRepository;

@RestController
public class HomeController {
@Autowired
	private StudentRepository studentRepository; 
	@GetMapping("/")
	public String index()
	{
		return "Welcome to spring boot crud application";
	}
	@PostMapping("/saveStudent")
	public Student saveData(@RequestBody Student student)
	{
		studentRepository.save(student);
		return student;
	}
	
	@GetMapping("/getAllStudent")
	public List<Student> getAll()
	{
		List<Student> studentList=studentRepository.findAll();
		return studentList;
	}
	
	@DeleteMapping("/deleteStudent/{rollno}")
	
	public String deleteStudent(@PathVariable int rollno)
	{
		Student student=studentRepository.findById(rollno).get();
		if(student!=null)
			studentRepository.delete(student);
			return "Deleteed Successfully!!";
	}
	
	@PutMapping("/updateData")
	public Student updateStudentData(@RequestBody Student student)
	{
		studentRepository.save(student);
		return student;
	}
	
	
	
	
}
