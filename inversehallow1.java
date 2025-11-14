import java.util.*;
public class inversehallow1 {
    public static void main(String []args)
    {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        for(int i=0;i<n;i++)
        {
            System.out.print("* ");
        }
        System.out.println();
        int space =1,space1=n;
        for(int i=0;i<n-1;i++)
        {
            for(int j=0;j<space;j++)
            {
                System.out.print(" ");
            }
            System.out.print("*");
            space++;
            if(i!=n-2)
            {
                for(int j=0;j<space1;j++)
                {
                    System.out.print(" ");
                }
                System.out.print("*");
                space1-=2;
            }
            System.out.println();
        }
    }
}
