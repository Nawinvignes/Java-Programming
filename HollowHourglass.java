import java.util.*;

public class HollowHourglass {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int row = s.nextInt(); // Number of rows

        // Upper-Half of the hourglass
        for (int i = row; i > 0; i--) {
            // Print leading spaces
            for (int j = 0; j < row - i; j++) {
                System.out.print("  ");
            }

            // Print stars and spaces
            for (int j = 1; j < 2 * i; j++) {
                if (i == 1 || i == row || j == 1 || j == 2 * i - 1) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }

        // Lower-Half of the hourglass
        for (int i = 2; i <= row; i++) {
            // Print leading spaces
            for (int j = 0; j < row - i; j++) {
                System.out.print("  ");
            }

            // Print stars and spaces
            for (int j = 1; j < 2 * i; j++) {
                if (i == row || j == 1 || j == 2 * i - 1) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
}
