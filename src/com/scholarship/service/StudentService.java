
	package com.scholarship.service;

	import java.util.List;
	import com.scholarship.Exceptions.StudentNotFoundException;
	import com.scholarship.model.Student;

	public interface StudentService {

	    // Create / Add student
	    void addStudent(Student student);

	    // Read all students
	    List<Student> getAllStudents();

	    // Read student by ID
	    Student getStudentById(int id) throws StudentNotFoundException;

	    // Update student
	    Student updateStudent(Student student) throws StudentNotFoundException;

	    // Delete student by ID
	    void deleteStudent(int id) throws StudentNotFoundException;
	}



