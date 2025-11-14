import java.util.*;
public class NormalizeString {
    public static String normalize(Map<String,String>mp,String a)
    {
        if(!a.contains("%"))
        {
            return a;
        }
        for(String st : mp.keySet())
        {
            String placeHolder = "%"+st+"%";
            if(a.contains(placeHolder))
            {
                a = a.replace(placeHolder,mp.get(st));
                return normalize(mp, a);
            }
        }
        return a;
    }
    public static void main(String []args)
    {
        Scanner s = new Scanner(System.in);
        String a = s.nextLine();
        Map<String, String> ans = new HashMap<>();
        ans.put("ABC", "413");
        ans.put("EFG", "7634%ABC%");
        String result = normalize(ans,a);
        System.out.print(result);
    }
}
