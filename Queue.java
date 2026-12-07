/**
 * Implements a generic queue.
 * 
 * @author (names)
 * @version (date)
 */
public class Queue<E> implements QueueInterface<E>
{
    private class Node<E>
    {
        private E value;
        private Node<E> next;
        private Node<E> previous;

        public Node(E value, Node<E> next)
        {
            this.value = value;
            this.next = next;
            this.previous = null;
        }
    }

    private Node<E> head;
    private Node<E> tail;

    public Queue()
    {
        head = null;
        tail = null;
    }

    public void enqueue(E element){
        Node<E> add = new Node(element, null);
        if (head != null){
            tail.next = add;
            tail = add;
        } else {
            tail = add;
            head = add;
        }
    }

    public E getFront(){
        if (head == null){
            return null;
        } else {
            return head.value;
        }
    }

    public boolean isEmpty(){
        if (head == null){
            return true;
        } else {
            return false;
        }
    }

    public void clear(){
        head = null;
        tail = null;
    }

    public E dequeue(){
        if (head == null){
            return null;
        } else {
            Node<E> front = head;
            head = head.next;
            if (head == null){
                tail = null;
            }
            
            return front.value;
        }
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
