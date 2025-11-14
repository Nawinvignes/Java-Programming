import java.util.*;
public class Selectionsort {
    public static void main(String []args)
    {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int a[] = new int[n];
        for(int i=0;i<n;i++)
        {
            a[i] = s.nextInt();
        }
        for(int i=0;i<n;i++)
        {
            int mini = Integer.MAX_VALUE;
            int ind =-1;
            boolean flag = false;
            for(int j=i;j<n;j++)
            {
                if(a[j]<mini)
                {
                    flag = true;
                    mini = a[j];
                    ind = j;
                }
            }
            if(flag)
            {
                int temp = a[i];
                a[i] = a[ind];
                a[ind] = temp;
            }
        }
        for(int in : a)
        {
            System.out.print(in+" ");
        }
    }
}
