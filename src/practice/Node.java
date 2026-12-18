package practice;
public class Node
{
    int value;
    Node left;
    Node right;
    public Node(int x)
    {
      this.value=x;
    }
  public static void display(Node root)
  {
      if(root==null)
      {
          return;
      }
      System.out.print(root.value+" --> ");
      if(root.left!=null)
      {
          System.out.print(root.left.value + " ");
      }
      if(root.right!=null)
      {
          System.out.print(root.right.value);
      }
      System.out.println(" ");
      display(root.left);
      display(root.right);
  }
  public static int size(Node root)
  {
    if(root==null)
    {
        return 0;
    }
    return 1+size(root.left)+size(root.right);
  }
    public static void main(String[] args)
    {
      Node root=new Node(2);
      Node a=new Node(4);
      Node b=new Node(10);
      root.left=a;
      root.right=b;
      Node c=new Node(6);
      Node d=new Node(5);
      a.left=c;
      a.right=d;
      Node e=new Node(11);
      b.right=e;
      display(root);
    }
}
