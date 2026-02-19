
import java.util.Scanner;

public class lower_diagonal_sum{
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int n, i, j, sum = 0;

        // Input size
        System.out.print("Enter size of square matrix: ");
        n = sc.nextInt();

        int a[][] = new int[n][n];

        // Input matrix
        System.out.println("Enter matrix elements:");
        for(i = 0; i < n; i++)
        {
            for(j = 0; j < n; j++)
            {
                a[i][j] = sc.nextInt();
            }
        }

        //sum of lower diagonal elements
        for(i = 0; i < n; i++)
        {
            for(j = 0; j < n; j++)
            {
                if(i>j)   // condition for lower diagonal
                {
                    sum = sum + a[i][j];
                }
            }
        }

        // Print matrix
        System.out.println("Matrix is:");
        for(i = 0; i < n; i++)
        {
            for(j = 0; j < n; j++)
            {
                System.out.print(a[i][j] + " ");
            }
            System.out.println();
        }

        // Output sum
        System.out.println("Sum of Upper Diagonal Elements = " + sum);
    }
}
