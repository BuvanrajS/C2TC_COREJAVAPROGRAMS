//Program to demonstrate  break statement
package com.tnsif.daytwo;
import java.util.*;
public class BreakDemo {
	public static void main(String[] args) {

		for (int i = 5; i < 10; i++) {
			if (i == 5)
				break;
			System.out.println(i);
		}
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter the Table Number");
		int val = scan.nextInt();
		for(int i=1;i<=10;i++) {
			System.out.println(i+" * "+val+" = "+i*val);
		}
	}
}
