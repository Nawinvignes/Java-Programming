import java.util.*;
public class inversetriangle {
    public static void main(String []args)
    {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int space = 0,star=1;
        for(int i=0;i<n;i++)
        {
            if(i==0)
            {
                for(int j=0;j<n;j++)
                {
                    System.out.print("* ");
                }
                System.out.println();
            }
            else
            {
                for(int j=0;j<n;j++)
                {
                    if(j==star || j==n-star)
                    {
                        System.out.print("* ");
                        star++;
                    }
                    else
                    {
                        System.out.print(" ");
                    }
                }
                System.out.println();
            }
        }
    }
}
