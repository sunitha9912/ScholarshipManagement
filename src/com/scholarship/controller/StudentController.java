
	package com.scholarship.controller;

	import java.util.List;
	import com.scholarship.Exceptions.StudentNotFoundException;
	import com.scholarship.model.Student;
	import com.scholarship.service.StudentService;
	import com.scholarship.service.StudentServiceImpl;

	public class StudentController {

	    public static void main(String[] args) {

	        StudentService service = new StudentServiceImpl();

	        // Add students
	        service.addStudent(new Student(1, "Alice", 85.5, "Eligible"));
	        service.addStudent(new Student(2, "Bob", 72.0, "Not Eligible"));
	        service.addStudent(new Student(3, "Charlie", 90.0, "Eligible"));
	        service.addStudent(new Student(4, "David", 60.0, "Not Eligible"));
	        service.addStudent(new Student(5, "Eve", 88.0, "Eligible"));

	        System.out.println("Students added successfully.\n");

	        // Show all students
	        System.out.println("All Students:");
	        System.out.println("----------------------------");
	        List<Student> students = service.getAllStudents();
	        for (Student s : students) {
	            System.out.println(s);
	        }

	        // Get student by ID
	        System.out.println("\nFetching student with ID: 3");
	        try {
	            Student student = service.getStudentById(3);
	            System.out.println(student);
	        } catch (StudentNotFoundException e) {
	            e.printStackTrace();
	        }

	        // Update student
	        System.out.println("\nUpdating student with ID: 2");
	        try {
	            Student updatedStudent = service.updateStudent(new Student(2, "Bob", 75.0, "Eligible"));
	            System.out.println("Updated Student: " + updatedStudent);
	        } catch (StudentNotFoundException e) {
	            e.printStackTrace();
	        }

	        // Delete student
	        System.out.println("\nDeleting student with ID: 4");
	        try {
	            service.deleteStudent(4);
	        } catch (StudentNotFoundException e) {
	            e.printStackTrace();
	        }

	        // Show all students after modifications
	        System.out.println("\nAll Students after modifications:");
	        System.out.println("----------------------------");
	        students = service.getAllStudents();
	        for (Student s : students) {
	            System.out.println(s);
	        }
	    }
	}


