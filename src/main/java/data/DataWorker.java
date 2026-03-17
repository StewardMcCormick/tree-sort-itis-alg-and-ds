package data;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class DataWorker {

	private final String filepath;

	public DataWorker(String filename) {
		this.filepath = filename;
	}

	public void generateTestData() throws IOException {
		int differenceFactor = 100;
		int currLen = 100;

		Random random = new Random();

		try {
			BufferedWriter writer = new BufferedWriter(new FileWriter(filepath));
			for (int i = 0; i < 100; i++) {
				for (int j = 0; j < currLen; j++) {
					int num = random.nextInt(-1000, 1000);
					writer.write(String.valueOf(num));
					if (j != currLen - 1) {
						writer.write(";");
					}
				}
				writer.newLine();
				currLen += differenceFactor;
			}
		} catch (IOException e) {
			System.out.println(e.getMessage());
		}
	}

	public void readMatrix(int[][] matrix) throws FileNotFoundException {
		try {
			BufferedReader in = new BufferedReader(new FileReader(filepath));

			int lineNum = 0;
			String line = in.readLine();
			while (line != null) {
				line = line.trim();
				String[] strInts = line.split(";");

				matrix[lineNum] = new int[strInts.length];
				matrix[lineNum] = Arrays.stream(strInts).toList()
						.stream()
						.mapToInt(s -> Integer.parseInt(s))
						.toArray();

				lineNum++;
				line = in.readLine();
			}
		} catch (IOException e) {
			System.out.println(e.getMessage());
		}
	}
}
