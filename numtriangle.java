import java.util.*;
public class numtriangle
{
    public static void main(String []args)
    {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int space = n, temp = 1,diff=0,num=1;
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<space;j++)
            {
                System.out.print("  ");
            }
            space--;
            int temp1 = temp;
            for(int j=0;j<num;j++)
            {
                System.out.print(temp1+" ");
                if(j<num/2)
                {
                    temp1--;
                }
                else
                {
                    temp1++;
                }
            }
            temp++;
            num+=2;
            System.out.println();
        }
    }
}