package arraypkg;

import java.util.Scanner;

public class MultiDimArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter row and column count: ");
		int rowCount=sc.nextInt();
		int colCount=sc.nextInt();
		int[][] ar=new int[rowCount][colCount];
		
		System.out.println("enter the numbers");
		for(int i=0;i<rowCount;i++) {
			for(int j=0;j<colCount;j++) {
				ar[i][j]=sc.nextInt();
			}
		}
		
		System.out.println("the array: ");
		for(int i=0;i<rowCount;i++) {
			for(int j=0;j<colCount;j++) {
				System.out.print(ar[i][j]+ " ");
			}
			System.out.println();
		}
		for(int[] row: ar) {
			for(int temp:row) {
				System.out.print(temp + " ");
			}
			System.out.println();
		}
	}

}
