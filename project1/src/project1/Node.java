package project1;

public class Node {
    public Node next;
    public Node prev;
    public String string;

    public Node(String s)
    {
        string = s;
        next = null;
        prev = null;
    }
    public Node(String s, Node n, Node p)
    {
        string = s;
        next = n;
        prev = p;
    }
  
    public String toString(){
        return this.string;
    }
}
