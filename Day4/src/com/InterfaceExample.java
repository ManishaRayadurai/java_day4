package com;

interface StudentAccess{
	 void fetchStudent(int id);
	 void editStudent(int id);
	 void saveStudent(Student student);
} 
class Student implements StudentAccess{
	public void fetchStudent(int id) {
		System.out.println("Fetching Student with ID: " + id);
	}
	public void editStudent(int id) {
        System.out.println("Editing Student with ID: " + id);
    }
	public void saveStudent(Student student) {
        System.out.println("Student details saved successfully.");
    }
    public void deleteStudent(int id) {
        System.out.println("Deleting Student with ID: " + id);
    }
}
public class InterfaceExample {
	public static void main(String[]args) {
		StudentAccess sa=new Student();
		sa.fetchStudent(101);
		sa.editStudent(101);
		sa.saveStudent(new Student());
		Student s1=new Student();
		s1.deleteStudent(101);
	}
}
