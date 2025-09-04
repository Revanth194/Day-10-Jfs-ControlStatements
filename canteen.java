package com.codegnan.javafundmentals;

import java.util.Scanner;

public class canteen{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		int choice;
		int tea=10;
		int cofee=15;
		int samosa=20;
		int teaQty=0,cofeeQty=0,samosaQty=0;
		double taxRate=0.05;
		
		do {
			System.out.println("Welcome to canteen 1. Viewing the menu  2.Ordering items  3.Viewing the bill  4.Exiting the system");
									
			System.out.println("Enter Your choice");
			choice = sc.nextInt();
		
			switch(choice) {
			
			case 1:
				System.out.println("Each item in the menu (Tea, Coffee, Samosa) should have a fixed price");
				System.out.println("1.Tea: ₹10");
				System.out.println("2.Coffee: ₹15");
				System.out.println("3. Samosa: ₹20");
				break;
			case 2:
				System.out.println("enter the item number to order (1-3)");
				int item=sc.nextInt();
				System.out.println("Enter quantity:");
				int qty=sc.nextInt();
				
				if(qty<=0) {
					System.out.println("quantity must be grater than 0");
				}
		
				switch(item) {
				
				case 1:
					teaQty+=qty;
					System.out.println(qty+" tea(s)added");
					break;
				case 2:
					cofeeQty+=qty;
					System.out.println(qty+" cofee(s)added");
					break;
				case 3:
					samosaQty+=qty;
					System.out.println(qty+" samosa(s)added");
					break;
					
				default:
					System.out.println("Invalid item number"
							+"Please choice between 1-3");
					break;
				}
				break;
			case 3:
				int teaTotal=teaQty*tea;
				int cofeeTotal=cofeeQty*cofee;
				int samosaTotal=samosaQty*samosa;
				
				int subTotal=teaTotal+cofeeTotal+samosaTotal;
				
				double tax=taxRate*subTotal;
				double grandToatl=subTotal+tax;
				
				System.out.println("===========BILL=========");
				if(teaQty==0) {
					System.out.println("Tea x : "+teaQty+" =$ "+teaTotal);	
				}
				if(cofeeQty==0) {
					System.out.println("Tea x : "+cofeeQty+" =$ "+cofeeTotal);	
				}
				if(samosaQty==0) {
					System.out.println("Tea x : "+samosaQty+" =$ "+samosaTotal);	
				}
				
				if(subTotal==0) {
					System.out.println("No item ordered yet");
				}else {
					System.out.println("sub total : "+subTotal);
					System.out.println("tax(5%) "+tax);
					System.out.println("total = "+grandToatl);
				}
				break;
			case 4:
				System.out.println("Thank you . existing system");
				break;
			default:
				System.out.println(" Invalid choice please enter between 1-4");
				
			}
		}while(choice!=4);
		
	}

}

		
		
		
