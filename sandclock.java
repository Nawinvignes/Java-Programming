import java.util.*;
public class sandclock {
    public static void main(String []args)
    {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        boolean flag = true;
        int space = 0,star=n;
        for(int i=0;i<(2*n)-1;i++)
        {
            for(int j=0;j<space;j++)
            {
                System.out.print(" ");
            }
            for(int j=0;j<star;j++)
            {
                System.out.print("* ");
            }
            if(i==n-1 && flag)
            {
                i--;
                flag = !flag;
                System.out.println();
                continue;
            }
            if(i<n-1)
            {
                space++;
                star--;
            }
            else{
                space--;
                star++;
            }
            System.out.println();
        }
    }
}
