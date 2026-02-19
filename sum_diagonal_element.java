import java.util.Scanner;
public class sum_diagonal_element {

	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter number of rows");
	int rows=sc.nextInt();
	System.out.println("Enter number of columns");
	int columns=sc.nextInt();
	int[][]matrix=new int[rows][columns];
	System.out.println("enter matrix element");
	for(int i=0;i<rows;i++) {
		for(int j=0;j<columns;j++) {
			matrix[i][j]=sc.nextInt();
			
		}
	}
		
	int sum=0;
	for(int i=0;i<rows;i++) {
		for(int j=0;j<columns;j++) {
			if(i==j) {
				sum+=matrix[i][j];
			}
		}
	}
	System.out.println("sum of diagonal elements="+sum);
	}

}
