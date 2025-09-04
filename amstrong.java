package coom.codegnan.javaconditional;

import java.util.Scanner;

public class amstrong {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		
		System.out.println("enter the number");
		int num=sc.nextInt();
		int temp=num;
		int numcopy=num;
		int ams=0;
		int count=0;
		while(num!=0){
			num/=10;
			count++;
		}
		while(temp!=0) {
			int rem=temp%10;
			 ams=ams+(int)Math.pow(rem, count);
			 temp=temp/10;
		}
		if(ams==numcopy) {
		System.out.println("given number is amstrong ");
	}else {
		System.out.println("given number is not a amstrong");

	}
	}}
