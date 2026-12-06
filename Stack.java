/**
 * Implements a generic stack.  
 * 
 * @author (names)
 * @version (date)
 */
public class Stack<E> implements StackInterface<E>
{
    private class Node<E>
    {
        private E value;
        private Node<E> next;

        public Node(E value, Node<E> next)
        {
            this.value = value;
            this.next = next;
        }
    }

    private Node<E> head;

    public Stack()
    {
        head = null;
    }

    //add the required methods here
    public void push(E element){
        if (head == null){
            head = new Node(element, null);
        } else {
            Node<E> nodeAdd = new Node(element, head);
            head = nodeAdd;
        }
    }

    public E pop(){
        Node<E> returnNode = new Node(head.value, head.next);
        if (head == null){
            throw new NullPointerException("The stack is empty.");
        } else {
            head = head.next;
        }
        return returnNode.value;
    }

    public E peek(){
        if (head == null){
            throw new NullPointerException("The stack is empty.");
        }
        return head.value;
    }

    public boolean isEmpty(){
        if (head.next == null){
            return true;
        }
        return false;
    }

    public void clear(){
        if (head == null){
            throw new NullPointerException("The stack is empty.");
        }
        head.value = null;
    }
}
