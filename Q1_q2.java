package com.LevelTwo;
import java.util.Scanner;
public class Q1_q2 {
	//method
	public static void CheckTriangle(int side1,int side2,int side3) {
		//valid triangle condition
		if(side1>=0 || side2>=0 || side3>=0) {
			System.out.println("not triangle");
		}
		//another condition 
		if(side1+side2<=side3 || side2+side3<=side1 || side3+side1<=side2) {
			System.out.println("not triangle");
		}
		
		if(side1==side2 && side2==side3) {
			System.out.println("equilateral");
		}else if(side1==side2 || side2==side3 || side3==side1) {
			System.out.println("isosceles");
		}else{
			System.out.println("scalene");
		}
	}
	
	//main method
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int side1=sc.nextInt();
		int side2=sc.nextInt();
		int side3=sc.nextInt();
		CheckTriangle(side1,side2,side3);
		sc.close();
	}
}
