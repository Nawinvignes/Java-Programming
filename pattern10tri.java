import java.util.*;
public class pattern10tri {
    public static void main(String []args)
    {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int zero=-1;
        for(int i=0;i<n;i++)
        {
            System.out.print("1");
            for(int j=0;j<zero;j++)
            {
                System.out.print("0");
            }
            zero++;
            if(i!=0)
            {
                System.out.print("1");
            }
            System.out.println();
        }
        s.close();
    }
}
