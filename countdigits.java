package coom.codegnan.javaconditional;

import java.util.Scanner;

public class countdigits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner=new Scanner(System.in);
		System.out.println("enter the number");
		int num=scanner.nextInt();
		
		int count=0;
		while(num!=0) {
			num/=10;
			count++;
			
		}
		System.out.println(" the count digits of given number is "+count);

	}

}
