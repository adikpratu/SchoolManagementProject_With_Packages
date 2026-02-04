package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Service.StudentService;
import com.example.demo.entity.Student;

@RestController
public class StudentController {
	@Autowired
	StudentService ss;

	@PostMapping("Student")
	public String addStudent(@RequestBody Student s) {
		ss.saveStudent(s);
		return "Student added";
	}

	@GetMapping("Student/{sId}")
	public String getStudent(@PathVariable int sId) {
		ss.getStudent(sId);
		return "Student getted ";
	}

	@DeleteMapping("Student/{sId}")
	public String  DeleteStudent(@PathVariable int sId) {
		ss.deleteStudent(sId);
		return "Student deleted";
	}

	@DeleteMapping("Students")
	public void DeleteAll() {
		ss.deleteAll();

	}
}
