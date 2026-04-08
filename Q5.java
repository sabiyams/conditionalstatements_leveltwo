package com.LevelTwo;
import java.util.*;
public class Q5 {
	//method
	public static void CheckDay(int n) {
		if(n>=0 && n<=5) {
			System.out.println("Good Night");
		}else if(n>=6 && n<=12) {
			System.out.println("Good Morning");
		}else if(n>=13 && n<=16) {
			System.out.println("Good Afternoon");
		}else if(n>=16 && n<=18){
			System.out.println("Good Evening");
		}else if(n>=18 && n<=23) {
			System.out.println("Good Night");
		}else {
			System.out.println("Invalid Number!");
		}
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		CheckDay(n);
		sc.close();
	}
}
