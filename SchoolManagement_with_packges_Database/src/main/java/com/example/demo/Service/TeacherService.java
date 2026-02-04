package com.example.demo.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Repository.TeacherRepo;
import com.example.demo.entity.Teacher;

@Service
public class TeacherService {
	@Autowired
	TeacherRepo tr;

	public void saveTeacher(Teacher t) {
		tr.save(t);
	}

	public Teacher getTeacher(int tId) {
		return tr.findById(tId).get();
	}

	public void deleteTeacher(int tId) {
		tr.deleteById(tId);
	}

	public void deleteAll() {
		tr.deleteAll();
	}
}
