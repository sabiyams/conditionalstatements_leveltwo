package com.LevelTwo;
import java.util.Scanner;
public class Q4 {

	//method
	public static void CheckMulti(int a,int b) {
		//edge case
		if(a==0 && b==0) {
			System.out.println("No");
		}
		//normal cases
		if(a%b==0 || b%a==0) {
			System.out.println("Yes");
		}else {
			System.out.println("No");
		}
	}
	//main method
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int b=sc.nextInt();
		CheckMulti(a,b);
		sc.close();
	}
}
