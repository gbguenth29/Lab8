/**
 * Implements a generic stack.  
 * 
 * @author Grace Guenthner
 * @version 12.06.26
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
            return null;
        }
        return head.value;
    }

    public boolean isEmpty(){
        if (head == null){
            return true;
        }
        return false;
    }

    public void clear(){
        head = null;
    }

    public int search(Object obj){
        int position = 1;
        boolean found = false;
        Node<E> finger = head;
        while (finger != null && found == false){
            //if both are null, found is true;
            if (obj == null){
                if (finger.value == null){
                    found = true;
                }
            } else if (obj.equals(finger.value)){
                found = true;
            }
            if (found == false) {
                finger = finger.next;
                position++;
            }
        }
        if (found == false){
            position = -1;
        }
        return position;
    }
    
    public String toString(){
        StringBuffer sb = new StringBuffer();
        Node<E> finger = head;
        while (finger != null){
            sb.append(finger.value);
            if (finger.next != null){
                sb.append(" ");
            }
            finger = finger.next;
        }
        return sb.toString();
    }
}
