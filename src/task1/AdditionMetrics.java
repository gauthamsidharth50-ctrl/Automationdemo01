package task1;

import java.util.Scanner;

public class AdditionMetrics {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the no of rows: ");
		int row=sc.nextInt();
		System.out.println("enter the no of columns: ");
		int col=sc.nextInt();
		int[][] a=new int[row][col];
		int[][] b=new int[row][col];
		int[][] sum=new int[row][col];
		System.out.println("enter the first metrix: ");
		
		
		for(int i=0;i<row;i++) {
			for(int j=0;j<col;j++) {
				a[i][j]=sc.nextInt();
			}
		}
		
		System.out.println("enter the second metrix: ");

		for(int i=0;i<row;i++) {
			for(int j=0;j<col;j++) {
				b[i][j]=sc.nextInt();
			}
		}
		
		for(int i=0;i<row;i++) {
			for(int j=0;j<col;j++) {
				sum[i][j]=a[i][j]+b[i][j];
			}
		}
		
		System.out.println("sum of metrices: ");
		for(int i=0;i<row;i++) {
			for(int j=0;j<col;j++) {
				System.out.print(sum[i][j] + " ");
			}
			System.out.println();
		}
	}

}
