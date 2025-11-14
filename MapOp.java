import java.util.*;
public class MapOp {
    public static void main(String []args)
    {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        Map<Integer,Integer>mp = new HashMap<>();
        for(int i=0;i<n;i++)
        {
            int k = s.nextInt();
            mp.put(k,mp.getOrDefault(k,0)+1);
        }
        for(Map.Entry<Integer,Integer>it : mp.entrySet())
        {
            // System.out.println(it.getKey()+" "+it.getValue());
        }
        for(int it : mp.values())
        {
            System.out.print(it+" ");
        }
        s.close();
    }
}
