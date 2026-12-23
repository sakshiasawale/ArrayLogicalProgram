package com.oddelements;

import java.util.Scanner;

public class OddElementArray {

	

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        int arr[] = new int[5];
	        int count = 0;

	        System.out.println("Enter Array Elements:");

	     
	        for(int i = 0; i < arr.length; i++) {
	            arr[i] = sc.nextInt();
	        }

	      
	        for(int i = 0; i < arr.length; i++) {

	            if(arr[i] % 2 != 0) {
	                count++;
	            }
	        }

	        System.out.println("Total Odd Elements = " + count);

	        sc.close();
	    
	}
}
