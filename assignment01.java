/**
 * Program to print a hollow diamond pattern using nested loops.
 * 
 * Pattern:
 *     *
 *    * *
 *   *   *
 *  *     *
 * *       *
 *  *     *
 *   *   *
 *    * *
 *     *
 */
public class assignment01 {
    public static void main(String[] args) {
        int n = 5; // Rows for the top half (including the middle)

        // Top half
        for (int i = 1; i <= n; i++) {
            // Print leading spaces
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            
            // Print first star
            System.out.print("*");
            
            // Print internal spaces and second star
            if (i > 1) {
                // Number of internal spaces is 2*i - 3
                for (int j = 1; j <= (2 * i - 3); j++) {
                    System.out.print(" ");
                }
                System.out.print("*");
            }
            System.out.println();
        }

        // Bottom half
        for (int i = n - 1; i >= 1; i--) {
            // Print leading spaces
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            
            // Print first star
            System.out.print("*");
            
            // Print internal spaces and second star
            if (i > 1) {
                // Number of internal spaces is 2*i - 3
                for (int j = 1; j <= (2 * i - 3); j++) {
                    System.out.print(" ");
                }
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
