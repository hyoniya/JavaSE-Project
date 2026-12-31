package mylab.student.control;

//Student 클래스 import
import mylab.student.entity.Student;
import mylab.student.exception.InvalidGradeException;

public class StudentTest {
	public static void main(String[] args) {
		//Student 객체생성
		Student student1 = new Student();
		//student1 객체에 이름, 학번, 전공정보 입력
		student1.setName("김민수");
		student1.setStudentId("2026001");
		student1.setMajor("컴퓨터공학");
		//학년정보 입력
		try {
			student1.setGrade(3);
			System.out.println(student1.getName() + " / " + student1.getMajor() + " / " + student1.getGrade() + "학년");
			//5학년으로 변경
			System.out.println("5학년으로 변경");
			student1.setGrade(5);
		} catch (InvalidGradeException e) {
			System.out.println(e.getMessage());
		}
		
		
	}

}
