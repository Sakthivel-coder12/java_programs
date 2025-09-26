import java.util.*;


public class leftview 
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
    public void left(Node root)
    {
        if(root == null)
        {
            return;
        }
        else
        {
            Queue<Node> qu = new LinkedList<>();
            qu.add(root);

            while(!qu.isEmpty())
            {
                int size = qu.size();
                for(int i =0;i<size;i++)
                {
                    Node temp = qu.poll();
                    if(i == size -1)
                    {
                        System.out.println(temp.data + " ");
                    }
                    if(temp.left != null)
                    {
                        qu.add(temp.left);
                    }
                    if(temp.right != null)
                    {
                        qu.add(temp.right);
                    }
                }
            }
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
    public static void main(String args[])
    {
        leftview br = new leftview();
        // Scanner ni = new Scanner(System.in);
        // Node root = null;
        // int n = ni.nextInt();
        // for(int i = 0;i<n;i++)
        // {
        //     int t = ni.nextInt();
        //     root = br.insert(root,t);
        // }
        Node root = new Node(10);
        root.left = new Node(5);
        root.right = new Node(15);
        root.left.left = new Node(4);
        root.left.right = new Node(9);
        root.right.left = new Node(12);
        root.right.right = new Node(20);

        br.inorder(root);
        System.out.println("\n\n");
        br.left(root);
        
    }
}
