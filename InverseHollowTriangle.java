import java.util.*;
public class InverseHollowTriangle {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter the number of rows: ");
        int n = s.nextInt();

        for (int i = 0; i < n; i++) {
            // Print leading spaces for alignment
            for (int j = 0; j < i; j++) {
                System.out.print(" ");
            }

            // Print stars and spaces for the hollow pattern
            for (int j = 0; j < 2 * (n - i) - 1; j++) {
                if(i==0)
                {
                    for(int k=0;k<n;k++)
                    {
                        System.out.print("* ");
                    }
                    break;
                }
                else if (j == 0 || j == 2 * (n - i) - 2) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }

            // Move to the next line
            System.out.println();
        }

        s.close();
    }
}
