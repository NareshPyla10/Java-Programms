package interviewQuestions;

import java.util.Scanner;

public class PrintingMatrix {
    public static void main(String[] args) {
        System.out.println("Enter your 9 Numbers: ");
        Scanner scanner = new Scanner(System.in);
        int[][] matrix = new int[3][3];

        for (int i=0;i<3;i++){
            for (int j=0;j<3;j++){
                matrix[i][j] = scanner.nextInt();
            }
        }

        System.out.println("Printing the matrix");
        for (int i=0;i<3;i++){
            for (int j=0;j<3;j++){
                System.out.print(matrix[i][j]+" ");
            }
            System.out.println();
        }

        scanner.close();
    }
}
