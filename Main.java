package OOPFundamentals;
import OOPFundamentals.Student;

import java.math.MathContext;

import OOPFundamentals.Courses;
public class Main {

	public static void main(String[] args) {
		Student student1 = new Student("Ramiro","Torres",1,70,1);
		Student student2 = new Student("Israel","Torres",2,50,1);
		Student student3 = new Student("Esteban","Torres",3,60,1);
		Student student4 = new Student("Guillermo","Torres",4,60,1);
		Student[] studArrayStudent = new Student[3];
		studArrayStudent[0] = student2;
		studArrayStudent[1] = student3;
		studArrayStudent[2] = student4;
		
		Courses mathCourse =  new Courses("Math", "Javier",1);
		student1.printFullName();
		System.out.println(student1.isApproved());
		student1.changeYearIfApproved();
		student2.changeYearIfApproved();
		mathCourse.enroll(student1);
		mathCourse.enroll(studArrayStudent);
		System.out.println(mathCourse.countStudents());
		System.out.println(mathCourse.bestGrade());
		mathCourse.unEnroll(student1);
		mathCourse.aboveAverage();
		mathCourse.ranking();
		
		
		
	}

}
