import java.util.List;
import java.util.ArrayList;
import java.util.Iterator;

public class LinkedListDeque61B<T> implements Deque61B<T>,Iterable<T>{
    private class Node{
        public T item;
        public Node next;
        public Node prev;
        public Node(T i,Node n,Node p){
            item=i;
            next=n;
            prev=p;
        }
    }

    private int size;
    private Node sentinel;

    public LinkedListDeque61B(){
        sentinel=new Node(null,null,null);
        sentinel.prev=sentinel;
        sentinel.next=sentinel;
        size=0;
    }

    @Override
    public void addFirst(T x){
        if(size==0){
            sentinel.next=new Node(x,sentinel,sentinel);
            sentinel.prev=sentinel.next;
        }
        else{
            sentinel.next.prev=new Node(x,sentinel.next,sentinel);
            sentinel.next=sentinel.next.prev;
        }
        size++;
    }

    @Override
    public void addLast(T x){
        if(size==0){
            sentinel.next=new Node(x,sentinel,sentinel);
            sentinel.prev=sentinel.next;
        }
        else{
            sentinel.prev.next=new Node(x,sentinel,sentinel.prev);
            sentinel.prev=sentinel.prev.next;
        }
        size++;
    }

    @Override
    public List<T> toList(){
        List<T> returnList = new ArrayList<>();
        Node i=sentinel.next;
        while(i!=sentinel){
            returnList.add(i.item);
            i=i.next;
        }
        return returnList;
    }

    @Override
    public boolean isEmpty(){
        return size==0;
    }

    @Override
    public int size(){
        return size;
    }

    @Override
    public T removeFirst(){
        if(size==0)
            return null;
        T ret=sentinel.next.item;
        sentinel.next=sentinel.next.next;
        sentinel.next.prev=sentinel;
        size--;
        return ret;
    }

    @Override
    public T removeLast(){
        if(size==0)
            return null;
        T ret=sentinel.prev.item;
        sentinel.prev=sentinel.prev.prev;
        sentinel.prev.next=sentinel;
        size--;
        return ret;
    }

    @Override
    public T get(int index){
        if(index>=size||index<0)
            return null;
        Node now=sentinel.next;
        while(index>0){
            index--;
            now=now.next;
        }
        return now.item;
    }

    private Node getRecursiveHelp(int index){
        if(index==0)
            return sentinel.next;
        return getRecursiveHelp(index-1).next;
    }

    @Override
    public T getRecursive(int index){
        if(index>=size||index<0)
            return null;
        return getRecursiveHelp(index).item;
    }

    private class MyIterator implements Iterator<T>{
        Node now;

        public MyIterator(){
            now=sentinel.next;
        }

        @Override
        public boolean hasNext(){
            return now!=sentinel;
        }
        public T next(){
            T ret=now.item;
            now=now.next;
            return ret;
        }
    }

    @Override
    public Iterator<T> iterator(){
        return new MyIterator();
    }

    @Override
    public boolean equals(Object other){
        if(this==other)
            return true;
        if(other==null)
            return false;
        if(other.getClass()!=this.getClass())
            return false;
        LinkedListDeque61B o=(LinkedListDeque61B) other;
        if(o.size()!=this.size())
            return false;
        Node i=o.sentinel.next,j=this.sentinel.next;
        while(j!=this.sentinel){
            if(i.item!=j.item)
                return false;
            i=i.next;
            j=j.next;
        }
        return true;
    }

    @Override
    public String toString(){
        List<String> ret=new ArrayList<>();
        for(T x:this)
            ret.add(x.toString());
        return String.join(", ",ret);
    }
}
