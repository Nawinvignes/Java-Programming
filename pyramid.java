import java.util.*;
public class pyramid {
    public static void main(String []args)
    {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int space = n;
        int star = 1;
        for(int i=0;i<=2*n;i++)
        {
            int temp = 1;
            for(int j=0;j<space;j++)
            {
                System.out.print(" ");
            }
            for(int j=0;j<star;j++)
            {
                System.out.print((temp++)+" ");
            }
            System.out.println();
            if(i<n)
            {
                space--;
                star++;
            }
            else
            {
                space++;
                star--;
            }
        }
    }
}
