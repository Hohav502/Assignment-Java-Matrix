package class_ITE_3rd.homework;

import java.util.Arrays;
import java.util.Scanner;

public class Matrix {
    public static void main(String[] args) {
        System.out.print("Enter rows:");
        int row = new Scanner(System.in).nextInt();
        System.out.print("Enter columns:");
        int col = new Scanner(System.in).nextInt();

        //Create array that ទទួលvalue from row and col
        int[][] matrixA = new int[row][col];
        int[][] matrixB = new int[row][col];
        System.out.println();
        System.out.println("Enter matrix A:");
        for (int i=0;i<row;i++){
            for (int j=0;j<col;j++){
                System.out.print("Input number ["+i+"]["+j+"]:");
                matrixA[i][j]=new Scanner(System.in).nextInt();
            }
        }

        System.out.println();

        System.out.println("Enter matrix B:");
        for (int i=0;i<row;i++){
            for (int j=0;j<col;j++){
                System.out.print("Input number ["+i+"]["+j+"]:");
                matrixB[i][j] = new Scanner(System.in).nextInt();
            }
        }
        System.out.println();

        //show info
        System.out.println("MatrixA");
        for (int i=0;i<matrixA.length;i++){
            System.out.print("| ");
            for (int j=0;j<matrixA[i].length;j++){
                System.out.print(matrixA[i][j]+" ");
            }
            System.out.println("|");
        }
        System.out.println();
        System.out.println("MatrixB");
        for (int i=0;i<matrixB.length;i++){
            System.out.print("| ");
            for (int j=0; j<matrixB[i].length;j++){
                System.out.print(matrixB[i][j]+" ");
            }
            System.out.println("|");
        }

        System.out.println();

        //MatrixA+MatrixB
        System.out.println("[+] Matrix A + Matrix B");
        int[][] result = new int[row][col];
        for (int i=0;i<row;i++){
            for (int j=0;j<col;j++){
                result[i][j]=matrixA[i][j]+matrixB[i][j];
            }
        }
       for (int i=0; i<result.length;i++){
           System.out.print("| ");
           for (int j=0;j<result.length;j++){
               System.out.print(result[i][j]+" ");
           }
           System.out.println("|");
       }


        System.out.println();
        //MatrixA-MatrixB
        System.out.println("[+] Matrix A - Matrix B");
        int[][] dork = new int[row][col];
        for (int i=0;i<row;i++){
            for (int j=0;j<col;j++){
                result[i][j]=matrixA[i][j]-matrixB[i][j];
            }
        }
        for (int i=0; i<dork.length;i++){
            System.out.print("| ");
            for (int j=0;j<dork.length;j++){
                System.out.print(result[i][j]+" ");
            }
            System.out.println("|");
        }


        // MatrixA x MatrixB
        System.out.println();
        System.out.println("[+] Matrix A x Matrix B");
        int[][] kun = new int[row][col];
        for (int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                result[i][j]=(matrixA[i][0]*matrixB[0][j])+(matrixA[i][1]*matrixB[1][j]);
            }
        }
        for (int i=0;i<kun.length;i++){
            System.out.print("| ");
            for (int j=0;j<kun.length;j++){
                System.out.print(result[i][j]+" ");
            }
            System.out.println("|");
        }

        //Reverse Matrix
        System.out.println();
        //Reverse MatrixA
        int[][] reverseA = new int[row][col];
        for (int i=0;i<row;i++){
            for (int j=0;j<col;j++){
                reverseA[i][j]=matrixA[row-1-i][col-1-j];
            }
        }
        //Reverse MatrixB
        int[][] reverseB = new int[row][col];
        for(int i=0;i<row;i++){
            for (int j=0;j<col;j++){
                reverseB[i][j]=matrixB[row-1-i][col-1-j];
            }
        }

        System.out.println("[+] Transpose Matrix A");
        for (int i=0;i<reverseA.length;i++){
            System.out.print("| ");
            for (int j=0;j<reverseA.length;j++){
                System.out.print(reverseA[i][j]+" ");
            }
            System.out.println("|");
        }
        System.out.println();
        System.out.println("[+] Transpose Matrix B");
        for (int i=0;i<reverseB.length;i++){
            System.out.print("| ");
            for (int j=0;j<reverseB.length;j++){
                System.out.print(reverseB[i][j]+" ");
            }
            System.out.println("|");
        }

    }
}
