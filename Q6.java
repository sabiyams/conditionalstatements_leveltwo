package com.LevelTwo;
import java.util.*;
public class Q6 {
	//method
	public static void CheckVote(int age) {
		if(age<0) {
			System.out.println("Invalid! number");
		}
	    else if(age>=18) {
			System.out.println("Eligible for vote!");
		}else {
			System.out.println("Not Eligible for vote!");
		}
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int age=sc.nextInt();
		CheckVote(age);
		sc.close();
	}
}
