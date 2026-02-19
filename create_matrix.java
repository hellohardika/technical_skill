package technical_skill;
import java.util.Scanner;

public class create_matrix{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        int r, c, i, j;

        // Input rows and columns 
        System.out.print("Enter number of rows: ");
        r = sc.nextInt();

        System.out.print("Enter number of columns: ");
        c = sc.nextInt();

        int a[][] = new int[r][c];

        // Input matrix elements
        System.out.println("Enter matrix elements:");

        for(i = 0; i < r; i++) {
        
            for(j = 0; j < c; j++) {
            
                a[i][j] = sc.nextInt();
            }
        }

        // Print the matrix
        System.out.println("Matrix is:");

        for(i = 0; i < r; i++) {
            for(j = 0; j < c; j++) {
            
                System.out.print(a[i][j] + " ");
            }
            System.out.println();
        }
    }
}
