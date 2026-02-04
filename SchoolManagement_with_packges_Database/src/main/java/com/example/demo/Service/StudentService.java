package com.example.demo.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Repository.StudentRepo;
import com.example.demo.entity.Student;

@Service
public class StudentService {
	@Autowired
	StudentRepo sr;

	public void saveStudent(Student s) {
		sr.save(s);
	}

	public Student getStudent(int sId) {
		return sr.findById(sId).get();
	}

	public void deleteStudent(int sId) {
		sr.deleteById(sId);
	}

	public void deleteAll() {
		sr.deleteAll();
	}
}
