import java.util.*;

public class GraphConversions {

    // i) Matrix → Edge List
    public static List<int[]> matrixToEdgeList(int[][] matrix) {
        List<int[]> edges = new ArrayList<>();
        int n = matrix.length;

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {  // avoid duplicates (undirected)
                if (matrix[i][j] == 1) {
                    edges.add(new int[]{i, j});
                }
            }
        }
        return edges;
    }

    // ii) Matrix → Adjacency List
    public static List<List<Integer>> matrixToAdjList(int[][] matrix) {
        int n = matrix.length;
        List<List<Integer>> adjList = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adjList.add(new ArrayList<>());
            for (int j = 0; j < n; j++) {
                if (matrix[i][j] == 1) {
                    adjList.get(i).add(j);
                }
            }
        }
        return adjList;
    }

    // iii) Edge List → Matrix
    public static int[][] edgeListToMatrix(List<int[]> edges, int n) {
        int[][] matrix = new int[n][n];

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            matrix[u][v] = 1;
            matrix[v][u] = 1; // undirected
        }

        return matrix;
    }

    // Helper method to print matrix
    public static void printMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            for (int val : row) {
                System.out.print(val + " ");
            }
            System.out.println();
        }
    }

    // Helper method to print edge list
    public static void printEdgeList(List<int[]> edges) {
        for (int[] edge : edges) {
            System.out.println(edge[0] + " - " + edge[1]);
        }
    }

    // Helper method to print adjacency list
    public static void printAdjList(List<List<Integer>> adjList) {
        for (int i = 0; i < adjList.size(); i++) {
            System.out.print(i + ": ");
            for (int neighbor : adjList.get(i)) {
                System.out.print(neighbor + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {

        int[][] matrix = {
                {0, 1, 1},
                {1, 0, 0},
                {1, 0, 0}
        };

        System.out.println("Adjacency Matrix:");
        printMatrix(matrix);

        System.out.println("\nMatrix → Edge List:");
        List<int[]> edges = matrixToEdgeList(matrix);
        printEdgeList(edges);

        System.out.println("\nMatrix → Adjacency List:");
        List<List<Integer>> adjList = matrixToAdjList(matrix);
        printAdjList(adjList);

        System.out.println("\nEdge List → Matrix:");
        int[][] newMatrix = edgeListToMatrix(edges, matrix.length);
        printMatrix(newMatrix);
    }
}