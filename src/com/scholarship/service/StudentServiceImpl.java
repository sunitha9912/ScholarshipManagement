
	package com.scholarship.service;

	import java.util.List;

	import com.scholarship.Dao.StudentDao;
	import com.scholarship.Dao.StudentDaoImpl;
	import com.scholarship.Exceptions.StudentNotFoundException;
	import com.scholarship.model.Student;

	public class StudentServiceImpl implements StudentService {

	    // DAO object
	    private StudentDao studentDao = new StudentDaoImpl();

	    // Create / Add student
	    @Override
	    public void addStudent(Student student) {
	        studentDao.save(student);
	    }

	    // Read all students
	    @Override
	    public List<Student> getAllStudents() {
	        return studentDao.findAll();
	    }

	    // Read student by ID
	    @Override
	    public Student getStudentById(int id) throws StudentNotFoundException {
	        return studentDao.findById(id);
	    }

	    // Update student
	    @Override
	    public Student updateStudent(Student student) throws StudentNotFoundException {
	        return studentDao.update(student);
	    }

	    // Delete student by ID
	    @Override
	    public void deleteStudent(int id) throws StudentNotFoundException {
	        studentDao.deleteById(id);
	    }
	}



