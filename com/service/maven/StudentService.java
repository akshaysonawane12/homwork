package com.service.maven;

import com.dao.maven.Studentdao;
import com.entities.Student;

public class StudentService {

	public void insertData(Student s) throws Exception {
		Studentdao sd = new Studentdao();
		sd.insertData(s);
	}
}