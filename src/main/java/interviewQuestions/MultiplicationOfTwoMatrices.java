package interviewQuestions;

public class MultiplicationOfTwoMatrices {
    public static void main(String[] args) {
        int[][] matrix1 = {{1,2,3},{4,5,6},{7,8,9}};
        int[][] matrix2 = {{1,2,3},{4,5,6},{7,8,9}};

        int rows1 = matrix1.length;
        int cols1 = matrix1[0].length;
        int cols2 = matrix2[0].length;

        int[][] matrix3 = new int[rows1][cols2];

        for (int i=0;i< rows1;i++){
            for (int j=0;j<cols2;j++){
                for (int k=0;k<cols1;k++){
                    matrix3[i][j] += matrix1[i][k] * matrix2[k][j];
                }
            }
        }

        for (int i=0;i<matrix3.length;i++){
            for (int j=0;j<matrix3.length;j++){
                System.out.print(matrix3[i][j]+ " ");
            }
            System.out.println();
        }
    }
}
