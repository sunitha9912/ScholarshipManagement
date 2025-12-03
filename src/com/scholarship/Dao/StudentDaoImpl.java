
	package com.scholarship.Dao;

	import java.util.ArrayList;
	import java.util.List;

	import com.scholarship.Exceptions.StudentNotFoundException;
	import com.scholarship.model.Student;

	public class StudentDaoImpl implements StudentDao {

	    // In-memory storage for students
	    private List<Student> studentList = new ArrayList<>();

	    // Create / Add student
	    @Override
	    public void save(Student student) {
	        studentList.add(student);
	        System.out.println(student + " added successfully.");
	    }

	    // Read all students
	    @Override
	    public List<Student> findAll() {
	        return studentList;
	    }

	    // Read student by ID
	    @Override
	    public Student findById(int id) throws StudentNotFoundException {
	        for (Student s : studentList) {
	            if (s.getId() == id) {
	                return s;
	            }
	        }
	        throw new StudentNotFoundException("Student with ID " + id + " not found.");
	    }

	    // Update student
	    @Override
	    public Student update(Student student) throws StudentNotFoundException {
	        for (int i = 0; i < studentList.size(); i++) {
	            if (studentList.get(i).getId() == student.getId()) {
	                studentList.set(i, student);
	                return student;
	            }
	        }
	        throw new StudentNotFoundException("Student with ID " + student.getId() + " not found. Cannot update.");
	    }

	    // Delete student by ID
	    @Override
	    public void deleteById(int id) throws StudentNotFoundException {
	        boolean found = false;
	        for (int i = 0; i < studentList.size(); i++) {
	            if (studentList.get(i).getId() == id) {
	                studentList.remove(i);
	                found = true;
	                System.out.println("Student with ID " + id + " deleted successfully.");
	                break;
	            }
	        }
	        if (!found) {
	            throw new StudentNotFoundException("Student with ID " + id + " not found. Cannot delete.");
	        }
	    }
	


}
