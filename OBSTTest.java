import java.util.*;

public class OBSTTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input number of keys
        System.out.print("Enter number of book IDs: ");
        int n = sc.nextInt();

        // Input and sort IDs
        int[] id = new int[n];
        System.out.print("Enter book IDs: ");
        for (int i = 0; i < n; i++) {
            id[i] = sc.nextInt();
        }
        Arrays.sort(id);

        // Input probabilities of success
        double[] p = new double[n];
        System.out.print("Enter probabilities of success (p): ");
        for (int i = 0; i < n; i++) {
            p[i] = sc.nextDouble();
        }

        // Input probabilities of failure
        double[] q = new double[n + 1];
        System.out.print("Enter probabilities of failure (q): ");
        for (int i = 0; i < n + 1; i++) {
            q[i] = sc.nextDouble();
        }

        sc.close();

        // Calculate and print OBST cost
        System.out.println("Minimum Cost required: " + OBST.OBSTCostCalculate(p, q));
    }
}
