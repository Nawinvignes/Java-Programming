import java.util.*;
public class hallowdiamond {
    public static void main(String []args)
    {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int space1 = n-1;
        int space2 = 1;
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<space1;j++)
            {
                System.out.print(" ");
            }
            space1--;
            System.out.print("*");
            if(i!=0)
            {
                for(int j=0;j<space2;j++)
                {
                    System.out.print(" ");
                }
                space2+=2;
                System.out.print("*");
            }
            System.out.println();
        }
        space1 = 1;
        space2-=4;
        for(int i=0;i<n-1;i++)
        {
            for(int j=0;j<space1;j++)
            {
                System.out.print(" ");
            }
            space1++;
            System.out.print("*");
            if(i!=n-2)
            {
                for(int j=0;j<space2;j++)
                {
                    System.out.print(" ");
                }
                System.out.print("*");
                space2-=2;
            }
            System.out.println();
        }
    }
}
