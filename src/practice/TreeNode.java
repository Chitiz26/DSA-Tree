package practice;
import com.sun.source.tree.Tree;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class TreeNode
{
    int value;
    TreeNode left;
    TreeNode right;
    public TreeNode(int value)
    {
        this.value=value;
    }
  public static void display(TreeNode root)
  {
      if(root==null)
      {
          return;
      }
      System.out.print(root.value+"--> ");
      if(root.left!=null)
      {
          System.out.print(root.left.value + " ");
      }
      if(root.right!=null)
      {
          System.out.print(root.right.value);
      }
      System.out.println();
      display(root.left);
      display(root.right);
  }
    public static void preOrderTreversal(TreeNode root) //Root Left Right
    {
       if(root==null)
       {
          return ;
       }
        System.out.println(root.value);
        preOrderTreversal(root.left);
        preOrderTreversal(root.right);
    }
    public static void postOrderTreversal(TreeNode root) //Left right Root
    {
       if(root==null)
       {
           return;
       }
       postOrderTreversal(root.left);
       postOrderTreversal(root.right);
       System.out.println(root.value);
    }
    public static void inOrderTreversal(TreeNode root)
    {
        if(root==null)
        {
            return;
        }
        inOrderTreversal(root.left);
        System.out.println(root.value);
        inOrderTreversal(root.right);
    }
    public static List<List<Integer>> levelOrderTreversal(TreeNode root)
    {
      List<List<Integer>> FinalList=new ArrayList<>();
      if(root==null)
      {
          return FinalList;
      }
        Queue<TreeNode> queue=new LinkedList<>();
        queue.add(root);
        while(!queue.isEmpty())
        {
            int size= queue.size();
            List<Integer> level=new ArrayList<>();
            for (int i=0;i<size;i++)
            {
                TreeNode temp=queue.poll();
                level.add(temp.value);
                if(temp.left!=null)
                {
                    queue.add(temp.left);
                }
                if(temp.right!=null)
                {
                   queue.add(temp.right);
                }
            }
                FinalList.add(level);
        }
        return FinalList;
    }
    public static int height(TreeNode root)
    {
        if(root == null)
            return 0;

        return 1 + Math.max(height(root.left), height(root.right));
    }
    public static  int size(TreeNode root)
    {
        if(root== null)
        {
          return 0;
        }
        return 1+size(root.left)+size(root.right);
    }
    public static void main(String[] args)
    {
      TreeNode root=new TreeNode(1);
      TreeNode a=new TreeNode(2);
      TreeNode b=new TreeNode(3);
      root.left=a;
      root.right=b;
      TreeNode c=new TreeNode(4);
      a.left=c;
      TreeNode d=new TreeNode(5);
      TreeNode e=new TreeNode(6);
      b.left=d;
      b.right=e;
      display(root);
        System.out.println("Pre Order Treversal");
      preOrderTreversal(root);
        System.out.println("Post Order Treversal");
      postOrderTreversal(root);
        System.out.println("In order Treversal");
        inOrderTreversal(root);
        System.out.println("Height");
        System.out.println(height(root));
        System.out.println("Size");
        System.out.println(size(root));
        System.out.println("Level Order Treversal");
        System.out.println(levelOrderTreversal(root));
    }
}
