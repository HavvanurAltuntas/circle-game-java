/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

// STUDENT_ID:244101054
// STUDENT_NAME:Havvanur Altuntaş

package assignment01;

import java.util.NoSuchElementException;

public class CircleGame{

    // READY / HAZIR
    private static class Node{
        int value;
        Node prev;
        Node next;
        
        Node(int value){
            this.value=value;
        }
    }
    private Node current;      // the player holding the bomb (null when empty)
    private int size;          // number of players
    private boolean reversed;  // false: forward = next (clockwise), true: forward = prev

    // READY / HAZIR: next node in the current direction.
    private Node forward(Node node){
        return reversed?node.prev:node.next;
    }

    // READY / HAZIR: previous node in the current direction.
    private Node backward(Node node){
        return reversed?node.next:node.prev;
    }

    // READY / HAZIR: empty circle.
    public CircleGame(){
    }

    // READY / HAZIR: values in clockwise order, current = values[0].
    public CircleGame(int[] values){
        if(values==null){
            throw new IllegalArgumentException("values must not be null");
        }
        for(int value:values){
            Node node=new Node(value);
            if(current==null){
                node.next=node;
                node.prev=node;
                current=node;
            }
            else{
                Node last=current.prev;   // clockwise end of the circle
                node.prev=last;
                node.next=current;
                last.next=node;
                current.prev=node;
            }
            size++;
        }
    }

    // READY / HAZIR
    public int size(){
        return size;
    }

    // READY / HAZIR
    public boolean isEmpty(){
        return size==0;
    }

    // READY / HAZIR
    public int current(){
        if (current==null){
            throw new NoSuchElementException("circle is empty");
        }
        return current.value;
    }

    // READY / HAZIR: new player right after current (in the current direction).
    public void insertAfter(int value){
        Node node=new Node(value);
        if(current==null){
            node.next=node;
            node.prev=node;
            current=node;
        } 
        else{
            Node a=current;
            Node b=forward(current);
            if(!reversed){
                node.prev=a;
                node.next=b;
                a.next=node;
                b.prev=node;
            } 
            else{
                node.next=a;
                node.prev=b;
                a.prev=node;
                b.next=node;
            }
        }
        size++;
    }

    // READY / HAZIR: moves the bomb 'steps' times (negative = backwards).
    public void move(int steps){
        if(current==null){
            throw new NoSuchElementException("circle is empty");
        }
        int k=Math.floorMod(steps,size);
        for(int i=0;i<k;i++){
            current=forward(current);
        }
    }

    // READY / HAZIR: O(1), only the direction flag changes.
    public void reverse(){
        reversed=!reversed;
    }

    // READY / HAZIR: values starting at current, in the current direction.
    public int[] toArray(){
        int[] out=new int[size];
        Node p=current;
        for(int i=0;i<size;i++){
            out[i]=p.value;
            p=forward(p);
        }
        return out;
    } 
    
    /**
    * TODO 1: Remove the current player in O(1) and return its value.
    * The new current is forward(old current). If the circle becomes empty,
    * current = null. Empty circle: throw new NoSuchElementException().
    *
    * Hint: the neighbours of 'current' are current.prev and current.next;
    * connect them to each other. Do not forget size and the one-player case.
    */
    
    public int removeCurrent(){        
        if(current==null){
            throw new java.util.NoSuchElementException("Circle is empty");
        }
        int removedValue=current.value;
        if(current.next==current){
            current=null;
        } 
        else{
            Node nextCurrent=forward(current);
            current.prev.next=current.next;
            current.next.prev=current.prev;
            current=nextCurrent;
        }
        size--;
        return removedValue;   
    }

    /**
    * TODO 2: Play until the circle is empty; return the values in leaving order.
    * One round:  v = removeCurrent();  stop if empty;  if (v < 0) reverse();  move(Math.abs(v));
    * Empty circle: return new int[0].
    */
    
    public int[] eliminateAll(){
        if(current==null){
            return new int[0];
        }
        int count=0;
        Node temp=current;
        do{
            count++;
            temp=temp.next;
        } 
        while(temp!=current);
        int[] result=new int[count];
        int index=0;
        while(current!=null){
            int v=removeCurrent();
            result[index++]=v;
            if(current==null){
                break;
            }
            if(v<0){
                reverse();
            }
            move(Math.abs(v));
        }
        return result;   
    }
     
    public static void main(String[] args){
    }
    
}
