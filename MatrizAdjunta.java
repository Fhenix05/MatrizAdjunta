import java.io.*;
import java.nio.file.*;
import java.util.*;

public class MatrizAdjunta {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ruta del archivo de texto con la matriz: ");
        String path = sc.nextLine().trim();

        try {
            double[][] A = LeerMatriz.readMatrixFromFile(path);

            System.out.println("Matriz leída:");
            LeerMatriz.printMatrix(A);

            double[][] adj = Matriz.adjugate(A);

            System.out.println("\nMatriz Adjunta:");
            LeerMatriz.printMatrix(adj);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}

class LeerMatriz {

    public static double[][] readMatrixFromFile(String filepath) throws IOException {
        List<String> lines = Files.readAllLines(Paths.get(filepath));
        if (lines.isEmpty()) throw new IllegalArgumentException("Archivo vacío");

        List<String> tokens = new ArrayList<>();
        for (String line : lines) {
            String[] parts = line.trim().split("\\s+");
            for (String p : parts) 
                if (!p.isEmpty()) tokens.add(p);
        }

        int idx = 0;
        int n = Integer.parseInt(tokens.get(idx++));
        double[][] M = new double[n][n];

        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                M[i][j] = Double.parseDouble(tokens.get(idx++));

        return M;
    }

    public static double[][] minorMatrix(double[][] A, int r, int c) {
        int n = A.length;
        double[][] M = new double[n - 1][n - 1];
        int mi = 0;

        for (int i = 0; i < n; i++) {
            if (i == r) continue;
            int mj = 0;
            for (int j = 0; j < n; j++) {
                if (j == c) continue;
                M[mi][mj++] = A[i][j];
            }
            mi++;
        }
        return M;
    }

    public static double determinant(double[][] A) {
        int n = A.length;
        if (n == 1) return A[0][0];
        if (n == 2) return A[0][0] * A[1][1] - A[0][1] * A[1][0];

        double det = 0.0;
        for (int j = 0; j < n; j++) {
            double[][] minor = minorMatrix(A, 0, j);
            det += A[0][j] * Math.pow(-1, j) * determinant(minor);
        }
        return det;
    }

    public static void printMatrix(double[][] M) {
        for (double[] row : M) {
            for (double v : row) System.out.printf("%10.4f", v);
            System.out.println();
        }
    }
}

class Matriz {

    public static double[][] transpose(double[][] M) {
        int n = M.length;
        double[][] T = new double[n][n];

        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                T[j][i] = M[i][j];

        return T;
    }

    public static double[][] adjugate(double[][] A) {
        int n = A.length;
        double[][] cof = new double[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                double[][] minor = LeerMatriz.minorMatrix(A, i, j);
                double detMinor = LeerMatriz.determinant(minor);
                cof[i][j] = Math.pow(-1, i + j) * detMinor;
            }
        }
        return transpose(cof);
    }
}
