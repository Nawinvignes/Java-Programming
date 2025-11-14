import java.util.*;
public class zig
{
    public static void main(String []args)
    {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int space = n+3, star = 1;
        for(int i=0;i<(2*n)-1;i++)
        {
            for(int j=0;j<star;j++)
            {
                System.out.print("*");
            }
            for(int j=0;j<space;j++)
            {
                System.out.print(" ");
            }
            for(int j=0;j<star;j++)
            {
                System.out.print("*");
            }
            if(i<n-1)
            {
                space-=2;
                star++;
            }
            else{
                star--;
                space+=2;
            }
            System.out.println();
        }
    }
}