import java.util.*;

public class verticalorder 
{
    static class Node
    {
        int data;
        Node left;
        Node right;
        Node(int val)
        {
            data = val;
            left = null;
            right = null;
        }
    }
    TreeMap<Integer,ArrayList<Integer>> pr = new TreeMap<>();
    public void inorder(Node root)
    {
        if(root == null)
        {
            return;
        }
        else
        {
            inorder(root.left);
            System.out.print(root.data + " ");
            inorder(root.right);
        }
    }
    public void ver(Node root,int hd)
    {
        if(root == null)
        {
            return;
        }
        else
        {
            pr.putIfAbsent(hd,new ArrayList<>());
            pr.get(hd).add(root.data);

            ver(root.left,hd-1);
            ver(root.right,hd+1);
        }
    }
    public void printans()
    {
        for(Map.Entry<Integer,ArrayList<Integer>> entry: pr.entrySet())
        {
            System.out.println(entry.getValue());
        }
    }
    public static void main(String args[])
    {
        verticalorder b = new verticalorder();
        Node root = new Node(10);
        root.left = new Node(5);
        root.right = new Node(15);
        root.left.left = new Node(4);
        root.left.right = new Node(9);
        root.right.left = new Node(12);
        root.right.right = new Node(20);
            
        b.inorder(root);
        System.out.println("\n\n");
        b.ver(root,0);
        b.printans();
    }
}
