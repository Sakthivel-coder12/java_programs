import java.util.*;

import org.w3c.dom.Node;
public class recoverbst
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
    Node prev = null;
    Node first = null;
    Node second = null;
    public boolean rebst(Node root)
    {
        if(root == null)
        {
            return false;
        }
        else
        {
            findswapped(root);
            if(first != null && second != null)
            {
                int temp = first.data;
                first.data = second.data;
                second.data = temp;
                return true;
            }
            return false;
        }
    }
    public void findswapped(Node root)
    {
        if(root == null)
        {
            return;
        }
        else
        {
            findswapped(root.left);
            if(prev != null && prev.data > root.data)
            {
                if(first == null)
                {
                    first  = prev;
                }
                second = root;
            }
            prev = root;
            findswapped(root.right);
        }
    }
    public Node insert(Node root,int data)
    {
        if(root == null)
        {
            return new Node(data);
        }
        else if(data < root.data)
        {
            root.left = insert(root.left, data);
        }
        else if(data > root.data)
        {
            root.right = insert(root.right,data);
        }
        return root;
    }
    public void inorder(Node root)
    {       
        if(root != null)
        {
            inorder(root.left);
            System.out.print(root.data + " ");
            inorder(root.right);
        }
        else
        {
            return;
        }
    }
    public static void main(String args[])
    {
        recoverbst br = new recoverbst();
        Scanner ni = new Scanner(System.in);
        Node root = null;
        int n = ni.nextInt();
        for(int i = 0;i<n;i++)
        {
            int t = ni.nextInt();
            root = br.insert(root,t);
        }

        
        // Node root = new Node(10);
        // root.left = new Node(15);
        // root.right = new Node(5);
        // root.left.left = new Node(4);
        // root.left.right = new Node(9);
        // root.right.left = new Node(12);
        // root.right.right = new Node(20);
        br.inorder(root);
        System.out.println("\n");
        boolean s = br.rebst(root);
        if(s)
        {
            br.inorder(root);
        }
        else
        {
            System.out.println("There is no recover bst traversal:  ");
        }
    }
}