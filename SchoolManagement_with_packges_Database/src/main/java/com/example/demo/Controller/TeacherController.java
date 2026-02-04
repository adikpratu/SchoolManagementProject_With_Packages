package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Service.TeacherService;
import com.example.demo.entity.Teacher;

@RestController
public class TeacherController {
	@Autowired
	TeacherService ts;

	@PostMapping("Teacher")
	public String addTeacher(@RequestBody Teacher t) {
		ts.saveTeacher(t);
		return "Teacher added";
	}
	@GetMapping("Teacher/{tId}")
	public String getTeacher(@PathVariable int tId) {
		ts.getTeacher(tId);
		return "Teacher geted";
		
	}
	@DeleteMapping("Teacher/{tId}")
	public String deleteTeacher(@PathVariable int tId) {
		ts.deleteTeacher(tId);
		return "Teacher Deleted";
	}
	@DeleteMapping("Teacher")
	public void deleteAll() {
		ts.deleteAll();
	}
}
