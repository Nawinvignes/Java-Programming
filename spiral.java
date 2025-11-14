import java.util.*;
public class spiral {
    public static void main(String []args)
    {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int num1=n+4,num2=0,num3=0;
        int temp = n, temp1 = n,temp2 = n;
        for(int i=0;i<n;i++)
        {
            int z = temp1;
            for(int j=0;j<num2;j++)
            {
                System.out.print(z+" ");
                z--;
            }
            for(int j=0;j<num1;j++)
            {
                System.out.print(temp+" ");
            }
            int y = temp2;
            for(int j=0;j<num3;j++)
            {
                System.out.print(y+" ");
                y++;
            }
            num2++;
            num3++;
            if(i!=0)
            {
                temp2--;
            }
            temp--;
            num1-=2;
            System.out.println();
        }
        temp2++;
        temp+=2;
        num2--;
        num1+=2;
        num3--;
        for(int i=0;i<n-1;i++)
        {
            int z = temp1;
            for(int j=0;j<num2;j++)
            {
                System.out.print(z+" ");
                z--;
            }
            for(int j=0;j<num1;j++)
            {
                System.out.print(temp+" ");
            }
            if(num1==0)
            {
                System.out.print(temp2+" ");
            }
            int y = temp2;
            for(int j=0;j<num3;j++)
            {
                System.out.print(y+" ");
                y++;
            }
            num2--;
            num3--;
            temp2++;
            temp++;
            num1+=2;
            System.out.println();
        }
    }
}
