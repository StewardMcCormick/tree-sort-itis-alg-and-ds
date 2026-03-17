import data.DataWorker;
import sort.TreeSort;

import java.io.IOException;

public class Main {

	public static void main(String[] args) throws IOException {
		TreeSort tree = new TreeSort();
		DataWorker worker = new DataWorker("./tree_sort_sem/src/main/java/data/data.txt");

		worker.generateTestData();

		int[][] data = new int[100][];
		worker.readMatrix(data);

		System.out.printf("%-10s | %-10s | %-10s%n", "Length", "Operations", "Time");
		for (int[] array : data) {
			long start = System.nanoTime();
			tree.sort(array);
			long end = System.nanoTime();
			System.out.printf("%-10d | %-10d | %-10d%n", array.length, tree.ops, end - start);
		}
	}
}


// 4, 5, 12, 3, 2, 1, 25, 13