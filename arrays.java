import java.util.Scanner;


public class arrays {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);

		System.out.println("Please eneter the number of rows for your array:");
		int rows = scanner.nextInt();

		System.out.println("Please enter the number of columns in your array:");
		int cols = scanner.nextInt();

		int[][] values = new int[rows][cols];

		for (int i = 0; i < rows; i++){

			for (int j = 0; j < cols; j++){

				values[i][j] = (int)(10 * Math.random());
				System.out.print(values[i][j]+" ");
			}
			
			System.out.println();
		}

		int[] array = new int[10];

		for (int i = 0; i < 10; i ++){

			array[i] = (int)(20 * Math.random());
			System.out.print(array[i]+" ");
		}

		System.out.println();

		Sort(array); 

		for (int i = 0; i < 10; i ++){
			System.out.print(array[i]+" ");
		}

	}

	private static void Sort(int[] array){

		for (int i = 1; i < array.length; i++){

			for (int j = i; j > 0; j--){

				if (array[j] < array[j-1]){

					int temp = array[j];
					array[j] = array[j-1];
					array[j-1] = temp;
				}

			}

		}

	}

}
