package com.sumofevenodd;

public class SumOfEvenOdd {

	 public static void main(String[] args) {

	        int arr[] = {10, 15, 20, 25, 30, 35};

	        int evenSum = 0;
	        int oddSum = 0;

	        for(int i = 0; i < arr.length; i++) {

	            if(arr[i] % 2 == 0) {
	                evenSum = evenSum + arr[i];
	            }
	            else {
	                oddSum = oddSum + arr[i];
	            }
	        }

	        System.out.println("Sum of Even Elements = " + evenSum);
	        System.out.println("Sum of Odd Elements = " + oddSum);
	    }
}
