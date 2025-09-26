import java.util.*;
public class topview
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
        TreeMap<Integer,Node> tm = new TreeMap<>();
        public void top(Node root,int hd)
        {
            if(root == null)
            {
                return;
            }
            if(!tm.containsKey(hd))
            {
                tm.put(hd,root);
            }
            top(root.left,hd-1);
            top(root.right,hd+1);
        }

        public void printans()
        {
            for(Node n:tm.values())
            {
                System.out.println(n.data);
            }
        }
        public static void main(String args[])
        {
            topview b = new topview();
            Node root = new Node(10);
            root.left = new Node(5);
            root.right = new Node(15);
            root.left.left = new Node(4);
            root.left.right = new Node(9);
            root.right.left = new Node(12);
            root.right.right = new Node(20);
            
            b.inorder(root);
            System.out.println("\n\n");
            b.top(root,0);
            b.printans();
        }
            
    }

