package technical_skill;
import java.util.Scanner;

public class frame_sum
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        int r, c, i, j, sum = 0;

        // Input rows and columns
        System.out.print("Enter number of rows: ");
        r = sc.nextInt();

        System.out.print("Enter number of columns: ");
        c = sc.nextInt();

        int a[][] = new int[r][c];

        // Input matrix elements
        System.out.println("Enter matrix elements:");
        for(i = 0; i < r; i++)
        {
            for(j = 0; j < c; j++)
            {
                a[i][j] = sc.nextInt();
            }
        }

        // Find sum of frame elements
        for(i = 0; i < r; i++)
        {
            for(j = 0; j < c; j++)
            {
                if(i == 0 || i == r-1 || j == 0 || j == c-1)
                {
                    sum = sum + a[i][j];
                }
            }
        }

        // Print result first
        System.out.println("Sum of Frame Elements = " + sum);

        // Print matrix at last
        System.out.println("Matrix is:");
        for(i = 0; i < r; i++)
        {
            for(j = 0; j < c; j++)
            {
                System.out.print(a[i][j] + " ");
            }
            System.out.println();
        }
    }
}
