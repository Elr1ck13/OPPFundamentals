package OOPFundamentals;

import java.util.ArrayList;
import java.util.HashMap;

import OOPFundamentals.Student;

public class Courses {
	String courseName;
	String professorName;
	int year;
	HashMap<String, Student> students;

	public Courses(String courseName, String professorName, int year) {
		this.courseName = courseName;
		this.professorName = professorName;
		this.year = year;
		this.students = new HashMap<>();
	}

	public void enroll(Student student) {
		students.put(Integer.toString(student.registration), student);
	}

	public void enroll(Student[] studentsArr) {
		for (Student stud:studentsArr) {
			enroll(stud);
		}
	}

	public void unEnroll(Student student) {
		if (student != null && students.containsKey(Integer.toString(student.registration))) {
			students.remove(Integer.toString(student.registration));
		}
		// TODO remove this student from the collection
		// Hint: check if that really is this student
	}

	public int countStudents() {
		return students.size();
	}

	public int bestGrade() {
		int mayor = 0;
		for (Student stud : students.values()) {
			if (mayor < stud.grade) {
				mayor = stud.grade;
			}
		}
		return mayor;
	}
}
