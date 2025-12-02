package coreJava_Task_04_Hometask_Arrays_and_Strings;

import java.util.Scanner;

public class TwoDArraySumAndMultiplication {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		System.out.println("Enter the number of rows for the matrix 1:");
		int rows1 = scanner.nextInt();
		System.out.println("Enter the number of columns for the matrix 1 :");
		int cols1 = scanner.nextInt();
		System.out.println("Enter the number of rows for the matrix 2 :");
		int rows2 = scanner.nextInt();
		System.out.println("Enter the number of columns for the matrix 2 :");
		int cols2 = scanner.nextInt();
		int[][] matrix1 = new int[rows1][cols1];
		int[][] matrix2 = new int[rows2][cols2];
		System.out.println("Enter elements of the matrix 1 :");
		for (int i = 0; i < rows1; i++) {
			for (int j = 0; j < cols1; j++) {
				matrix1[i][j] = scanner.nextInt();
			}
		}
		System.out.println("Enter elements of the matrix 2 :");
		for (int i = 0; i < rows2; i++) {
			for (int j = 0; j < cols2; j++) {
				matrix2[i][j] = scanner.nextInt();
			}
		}
		System.out.println("Enter 1 for addition or 2 for multiplication:");
		int choice = scanner.nextInt();

		if (choice == 1) {
			if (rows1 == rows2 && cols1 == cols2) {
				int[][] result = addMatrices(matrix1, matrix2);
				System.out.println("Result of matrix addition:");
				printMatrix(result);
			} else {
				System.out.println("Matrices cannot be added due to different dimensions.");
			}
		} else if (choice == 2) {
			if (cols1 == rows2) {
				int[][] result = multiplyMatrices(matrix1, matrix2);
				System.out.println("Result of matrix multiplication:");
				printMatrix(result);
			} else {
				System.out.println("Matrices cannot be multiplied due to incompatible dimensions.");
			}
		} else {
			System.out.println("Invalid choice.");
		}

		scanner.close();
	}

	public static int[][] addMatrices(int[][] matrix1, int[][] matrix2) {
		int rows = matrix1.length;
		int cols = matrix1[0].length;
		int[][] result = new int[rows][cols];

		for (int i = 0; i < rows; i++) {
			for (int j = 0; j < cols; j++) {
				result[i][j] = matrix1[i][j] + matrix2[i][j];
			}
		}

		return result;
	}

	public static int[][] multiplyMatrices(int[][] matrix1, int[][] matrix2) {
		int rows1 = matrix1.length;
		int cols1 = matrix1[0].length;
		int cols2 = matrix2[0].length;
		int[][] result = new int[rows1][cols2];

		for (int i = 0; i < rows1; i++) {
			for (int j = 0; j < cols2; j++) {
				result[i][j] = 0;
				for (int k = 0; k < cols1; k++) {
					result[i][j] += matrix1[i][k] * matrix2[k][j];
				}
			}
		}

		return result;
	}

	public static void printMatrix(int[][] matrix) {
		for (int[] row : matrix) {
			for (int element : row) {
				System.out.print(element + " ");
			}
			System.out.println();
		}
	}
}
