package com.sumofevenandoddindices;

public class SumofEvenandOddIndices {

	
	    public static void main(String[] args) {

	        int arr[] = {10, 20, 30, 40, 50, 60};

	        int evenSum = 0;
	        int oddSum = 0;

	        for(int i = 0; i < arr.length; i++) {

	            if(i % 2 == 0) {
	                evenSum = evenSum + arr[i];
	            }
	            else {
	                oddSum = oddSum + arr[i];
	            }
	        }

	        System.out.println("Sum of Even Indices = " + evenSum);
	        System.out.println("Sum of Odd Indices = " + oddSum);
	    }
	
}
