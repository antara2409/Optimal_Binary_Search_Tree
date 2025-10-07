public class OBST {
    public static double OBSTCostCalculate(double[] p, double[] q) {
        int n = p.length;

        // e[i][j] holds the cost of the OBST for keys i to j-1
        double[][] e = new double[n + 1][n + 1];
        double[][] w = new double[n + 1][n + 1];
        int[][] root = new int[n + 1][n + 1]; // To track roots, optional

        // Initialize base cases: empty subtrees
        for (int i = 0; i <= n; i++) {
            e[i][i] = q[i];
            w[i][i] = q[i];
        }

        // l is length of the subtree
        for (int l = 1; l <= n; l++) {
            for (int i = 0; i <= n - l; i++) {
                int j = i + l;
                e[i][j] = Double.MAX_VALUE;
                w[i][j] = w[i][j - 1] + p[j - 1] + q[j];

                // Try all roots from i to j-1
                for (int r = i; r < j; r++) {
                    double cost = e[i][r] + e[r + 1][j] + w[i][j];
                    if (cost < e[i][j]) {
                        e[i][j] = cost;
                        root[i][j] = r;
                    }
                }
            }
        }

        return e[0][n]; // Minimum cost for keys 0 to n-1
    }
}

