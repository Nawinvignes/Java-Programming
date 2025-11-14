import java.util.*;
public class omega {
    public static void main(String []args)
    {
        Scanner s = new Scanner(System.in);
        String st = s.nextLine();
        int n = st.length();
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<n;j++)
            {
                if(i==j)
                {
                    System.out.print(st.charAt(i));
                }
                else if(j==(n-i-1))
                {
                    System.out.print(st.charAt(i));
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
