import java.util.*;
public class pattern01 {
    public static void main(String[]args)
    {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        boolean flag = true;
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<i;j++)
            {
                if(flag==true)
                {
                    System.out.print("1");
                    flag = false;
                }
                else
                {
                    System.out.print("0");
                    flag = true;
                }
            }
            System.out.println();
        }
        s.close();
    } 
}
