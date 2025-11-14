import java.util.*;
public class pascal {
    public static void main(String []args)
    {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<n-i;j++)
            {
                System.out.print(" ");
            }
            int value=1;
            for(int j=0;j<=i;j++)
            {
                System.out.print(value+" ");
                value = (value*(i-j))/(j+1);
            }
            System.out.println();
        }
        s.close();
    }
}
