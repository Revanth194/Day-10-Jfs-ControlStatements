package coom.codegnan.javaconditional;

import java.util.Scanner;

public class palindrom {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("enter the number");
		int num=sc.nextInt();
		int temp=num;
		int rev=0,rem;
		
		
		while(num!=0) {
			rem=num%10;
			rev=rev*10+rem;
			num=num/10;		
		}
		
		if(temp==rev) {
			System.out.println("given number "+temp+" is palindrome");
		}else {
			System.out.println("given number "+temp+" is not a  palindrome");

		}
		

	}

}
