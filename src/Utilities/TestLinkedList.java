/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Utilities;

/**
 *
 * @author toila
 */
public class TestLinkedList {

class Node<T>{
    T data;
    Node next;
    public Node(T data){
        this.data =  data;
        next = null;
    }
}

class myLinkedList {
    
    //1 -> 2 -> 3 - > null
    
    public Node rever(Node head){
        Node current  = head;
        Node pre = null;
        Node next;
        
        while  (current != null){
            next = current.next;
            current.next = pre;
            pre = current;
            current = next;
        }
        return pre;
    }
}
    
}
