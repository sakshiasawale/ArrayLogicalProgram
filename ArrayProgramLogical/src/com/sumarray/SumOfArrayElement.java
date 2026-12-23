package com.sumarray;

//Write a program to find the sum of all elements in an array.

public class SumOfArrayElement {

	public static void main(String[] args) {
		
		        int arr[] = {10, 20, 30, 40, 50};
		        int sum = 0;

		        for(int i = 0; i < arr.length; i++) {
		            sum = sum + arr[i];
		        }

		        System.out.println("Sum = " + sum);
		    }
		
	
}
