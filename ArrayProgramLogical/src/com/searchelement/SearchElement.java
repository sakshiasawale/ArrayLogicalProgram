package com.searchelement;

public class SearchElement {


	    public static void main(String[] args) {

	        int arr[] = {10, 20, 30, 40, 50};

	        int search = 30;
	        boolean found = false;

	        for(int i = 0; i < arr.length; i++) {

	            if(arr[i] == search) {
	                found = true;
	                System.out.println("Element Found at Index: " + i);
	                break;
	            }
	        }

	        if(found == false) {
	            System.out.println("Element Not Found");
	        }
	    }
}
