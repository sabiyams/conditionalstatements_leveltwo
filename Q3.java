package com.LevelTwo;

import java.util.Scanner;
public class Q3 {
	
	//method
	public static void CheckGrade(int marks) {
		if(marks<0 || marks>100) {
			System.out.println("Invalid marks!");
		}
		//grading print
		if(marks>=90 && marks<=100) {
			System.out.println('A');
		}else if(marks>=80 && marks<=89) {
			System.out.println('B');
		}else if(marks>=70 && marks<=79) {
			System.out.println('C');
		}else if(marks>=60 && marks<=69) {
			System.out.println('D');
		}else {
			System.out.println('F');
		}
	}
	
	//main method
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int marks=sc.nextInt();
		CheckGrade(marks);
		sc.close();
	}
}
