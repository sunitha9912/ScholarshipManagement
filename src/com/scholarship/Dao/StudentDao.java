
	package com.scholarship.Dao;

	import java.util.List;
	import com.scholarship.Exceptions.StudentNotFoundException;
	import com.scholarship.model.Student;

	public interface StudentDao {

	    // Create or save student
	    void save(Student student);

	    // Read all students
	    List<Student> findAll();

	    // Read student by ID
	    Student findById(int id) throws StudentNotFoundException;

	    // Update student
	    Student update(Student student) throws StudentNotFoundException;

	    // Delete student by ID
	    void deleteById(int id) throws StudentNotFoundException;
	}



