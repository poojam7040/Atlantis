package data;

import java.util.Arrays;

public class LeetCode {

	public static void main(String[] args) {

		
		int k = 4 ;

		int [][]arr = {{1,3,-1,-3,5,3,6,7},
				{1,3,-1,-3,5,3,6,7},
				{1,3,-1,-3,5,3,6,7},
				{1,3,-1,-3,5,3,6,7},
				{1,3,-1,-3,5,3,6,7},
				{1,3,-1,-3,5,3,6,7}};
		int [][]karr = new int[6][1];
		
		for(int i = 0; i < arr.length-1 ; i++) {
			int max = 0;
			for(int j = i ; j<i+k; j++) {
				if(arr[i][j] > max) {
					max = arr[i][j];
				}
			
				karr[i][0]= max;
			}

			
		}

		printArray(arr);
		System.out.println("---------------------------------------");
		printArray1(karr);


	}



	public static void printArray(int [][]arr) {

		for(int i = 0; i <arr.length ; i++) {
			
			for(int j = 0 ; j<8; j++) {

             System.out.print(arr[i][j]+" ");
			}
            System.out.println();

		}
	}
	
	public static void printArray1(int [][]arr) {

		for(int i = 0; i <arr.length ; i++) {
			
			for(int j = 0 ; j<1; j++) {

             System.out.print(arr[i][j]);
			}
            System.out.println();

		}
	}
	
}

