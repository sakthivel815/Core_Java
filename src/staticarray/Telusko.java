package staticarray;

import java.util.Scanner;

class Student{
	int rollno;
	String name;
	int marks;
}

public class Telusko {

	public static void main(String[] args) {
		
		Student s1=new Student();
		s1.rollno=1;
		s1.name="sakthi";
		s1.marks=100;
		
		Student s2=new Student();
		s2.rollno=2;
		s2.name="sarath";
		s2.marks=98;
		
		Student student[]=new Student[2];
		student[0]=s1;
		student[1]=s2;
		
		for(int i=0;i<student.length;i++) {
			System.out.println(student[i].name+":"+student[i].marks);
		}
			
		for(Student stud:student) {
			System.out.println(stud.name+":"+stud.marks);
		}
		
				
		
		
//		 TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter your row size");
		int row=sc.nextInt();
		System.out.println("Enter your col size");
		int col=sc.nextInt();
		sc.nextLine();
		String[][] studentrecords=new String[row][col];
		for(int i=0;i<studentrecords.length;i++) {
			for(int j=0;j<studentrecords[i].length;j++) {
				System.out.println("Student record:"+"row:"+i+",col"+j);
				studentrecords[i][j]=sc.nextLine();
			}
		}
		
		
		for(int i=0;i<studentrecords.length;i++) {
			for(int j=0;j<studentrecords[i].length;j++) {
				System.out.print(studentrecords[i][j]);
			}
			System.out.println();
		}
		
	
	}
	}

