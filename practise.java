import java.util.*;
class TreeNode
{
    int val;
    TreeNode left,right;
    TreeNode(int value)
    {
        this.val = value;
        this.left = this.right = null;
    }
}
public class practise
{
    public static TreeNode buildTree(ArrayList<Integer>list)
    {
        if(list.size()==0)
        {
            return null;
        }
        int k = 1;
        Queue<TreeNode>q = new LinkedList<>();
        TreeNode root = new TreeNode(list.get(0));
        q.add(root);
        while(!q.isEmpty())
        {
            int n = q.size();
            for(int i=0;i<n;i++)
            {
                TreeNode temp = q.poll();
                if(temp.left==null && k<list.size())
                {
                    temp.left = new TreeNode(list.get(k++));
                    q.add(temp.left);
                }
                if(temp.right==null && k<list.size())
                {
                    temp.right = new TreeNode(list.get(k++));
                    q.add(temp.right);
                }
            }
        }
        return root;
    }
    public static void levelOrder(TreeNode root,ArrayList<ArrayList<Integer>>ans)
    {
        if(root==null)
        {
            return;
        }
        Queue<TreeNode>q = new LinkedList<>();
        q.add(root);
        while(!q.isEmpty())
        {
            int n = q.size();
            ArrayList<Integer>level = new ArrayList<>();
            for(int i=0;i<n;i++)
            {
                TreeNode temp = q.poll();
                if(temp.left!=null)
                {
                    q.add(temp.left);
                }
                if(temp.right!=null)
                {
                    q.add(temp.right);
                }
                level.add(temp.val);
            }
            ans.add(level);
        }
        return;
    }
    public static ArrayList<Integer> findLeaves(TreeNode root)
    {
        ArrayList<Integer>leaves = new ArrayList<>();
        if(root==null)
        {
            return leaves;
        }
        Queue<TreeNode>q = new LinkedList<>();
        q.add(root);
        while(!q.isEmpty())
        {
            int n = q.size();
            for(int i=0;i<n;i++)
            {
                TreeNode temp = q.poll();
                if(temp.left==null && temp.right==null)
                {
                    leaves.add(temp.val);
                }
                if(temp.left!=null)
                {
                    q.add(temp.left);
                }
                if(temp.right!=null)
                {
                    q.add(temp.right);
                }
            }
        }
        return leaves;
    }
    public static void leavesByRec(TreeNode root,ArrayList<Integer>leaf)
    {
        if(root==null)
            return;
        if(root.left==null && root.right==null)
        {
            leaf.add(root.val);
            return;
        }
        leavesByRec(root.left, leaf);
        leavesByRec(root.right, leaf);
    }
    public static void main(String []args)
    {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        TreeNode root = null;
        ArrayList<Integer>list = new ArrayList<>();
        for(int i=0;i<n;i++)
        {
            int k = s.nextInt();
            list.add(k);
        }
        root = buildTree(list);
        ArrayList<ArrayList<Integer>>ans = new ArrayList<>();
        levelOrder(root,ans);
        ArrayList<Integer>leaves = findLeaves(root);
        ArrayList<Integer>leaf = new ArrayList<>();
        leavesByRec(root,leaf);
        for(ArrayList<Integer>it : ans)
        {
            for(int in : it)
            {
                System.out.print(in+" ");
            }
            System.out.println();
        }
        for(int in : leaves)
        {
            System.out.print(in+" ");
        }
        s.close();
    }
}