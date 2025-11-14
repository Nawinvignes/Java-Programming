import java.util.*;
public class hallowtriangle {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter the number of rows: ");
        int n = s.nextInt();
        for (int i = 0; i < n; i++) {
            // Loop for printing spaces before the stars
            for (int j = 0; j < n - i - 1; j++) {
                System.out.print(" ");
            }
            // Loop for printing the hollow triangle pattern
            for (int j = 0; j < 2 * i + 1; j++) {
                if (j == 0 || j == 2 * i) {
                    System.out.print("*");
                } 
                else if(i == n - 1)
                {
                    for(int k=0;k<n-1;k++)
                    {
                        System.out.print(" *");
                    }
                    break;
                }
                else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }

        s.close();
    }
}
