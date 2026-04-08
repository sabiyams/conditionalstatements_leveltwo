package com.LevelTwo;
import java.util.*;
public class Q7 {
	//method
	public static void Checktwonum(int a,int b) {
		if(a<0 && b<0) {
			System.out.println("Invalid number!");
		}else if(a%2==0 && b%2==0) {
			System.out.println("both are even");
		}else if(a%2!=0 && b%2!=0) {
			System.out.println("both are odd");
		}else {
			System.out.println("one is even and one is odd");
		}
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int b=sc.nextInt();
		Checktwonum(a,b);
		sc.close();
	}
}
