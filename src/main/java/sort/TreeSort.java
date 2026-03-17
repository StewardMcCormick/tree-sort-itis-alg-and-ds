package sort;

public class TreeSort {

	public int ops;

	private static class Node {
		int value;

		Node left;

		Node right;

		public Node(int value) {
			this.value = value;
		}
	}

	private Node insert(Node root, int value) {
		if (root == null) {
			return new Node(value);
		}

		if (value < root.value) {
			root.left = insert(root.left, value);
		} else {
			root.right = insert(root.right, value);
		}

		return root;
	}

	private void inOrder(Node root, int[] result, int[]idx) {
		if (root != null) {
			inOrder(root.left, result, idx);
			result[idx[0]++] = root.value;
			inOrder(root.right, result, idx);
		}
	}

	public void sort(int[] array) {
		Node root = null;
		ops = 0;

		int[] idx = new int[]{0};
		for (int elem : array) {
			root = insert(root, elem);
		}

		inOrder(root, array, idx);
	}
}
