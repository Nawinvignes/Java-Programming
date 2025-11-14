import java.util.*;
public class hallowtriangle1 {
    public static void main(String []args)
    {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int space = n-1,space1=0;
        for(int i=0;i<n-1;i++)
        {
            for(int j=0;j<space;j++)
            {
                System.out.print(" ");
            }
            space--;
            System.out.print("*");
            if(space1>0)
            {
                for(int j=0;j<space1;j++)
                {
                    System.out.print(" ");
                }
                System.out.print("*");
            }
            if(space1==0)
            {
                space1=1;
            }
            else{
                space1+=2;
            }
            System.out.println();
        }
        for(int i=0;i<n;i++)
        {
            System.out.print("* ");
        }
    }
}
