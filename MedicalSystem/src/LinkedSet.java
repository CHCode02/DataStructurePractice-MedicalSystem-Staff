
import java.util.Iterator;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author nocry
 */
public class LinkedSet<T> implements SetInterface<T>{
    Node firstNode;
    
    private int noOfEntries = 0;
 
    
     private class Node{
        private T data;
        private Node next;
   
        
        public Node(T data){
          
            this.data = data;
            next = null;
        }
        
        public Node(T data, Node node){
  
            this.data = data;
            this.next = node;
        }

        public T getData() {
            return data;
        }

        public void setData(T data) {
            this.data = data;
        }

        public Node getNext() {
            return next;
        }

        public void setNext(Node next) {
            this.next = next;
        }
        
        
    }
  
   @Override
  public boolean contain(int hashCode){
      Node current = firstNode;

      while(current != null){
          if(current.data.hashCode() == hashCode){
              return true;
          }
          current = current.next;
      }
      
      return false;
  }
  
  public boolean isEmpty(){
      return firstNode == null;
  }
  
  public boolean insert(T newEntry){
      if(!contain(newEntry.hashCode())){
          Node newNode = new Node(newEntry);
          
          if(isEmpty()){
              firstNode = newNode;
          }
          
          else{
              Node currentNode = firstNode;
              while(currentNode.next !=null){
                  currentNode = currentNode.next;
              }
              currentNode.next = newNode;
          }
          
          noOfEntries++;
          return true;
      }
      return false;
  }
  
  public boolean remove(int targetEntry){
       boolean found = false;
      Node previous, current;
 
         previous = firstNode;
         current = firstNode.next;
         if(previous.data.hashCode() == targetEntry){
             firstNode = current;
             found = true;
         }
         for (int look=0; look < noOfEntries && !found; look++){
            if (current.data.hashCode() == targetEntry)
               found = true;
            else
            {
               previous = current;
               current = current.next;
            }

         }

         
         previous.setNext(current.next);
      
         
      noOfEntries--;
 
      return found;
  }
  
  public Iterator<T> getIterator(){
      return new LinkedSetIterator();
  }
 
 
 
   private class LinkedSetIterator implements Iterator<T>{
       Node currentNode;
       int counter = 0;
       
       public LinkedSetIterator(){
           this.currentNode = firstNode;
       }
       
       public boolean hasNext(){
           return currentNode != null;
       }
       
       public T next(){
           
           T returnValue = currentNode.data;
     
           currentNode = currentNode.next;
  
           return returnValue;
       }
   }
   
   public void addAll(LinkedSet set){
       Iterator<T> iterator = set.getIterator();
       
       while(iterator.hasNext()){
           insert(iterator.next());
           System.out.println("0");
       }
   }
   
  
//  public boolean checkSubset(Set target){
//      Iterator itr = target.iterator();
//      boolean subset = true;
//      while(itr.hasNext()){
//          Object element = itr.next();
//          
//          if(!contains((T)element)){
//              return false;
//          }
//      }
//      return true;
//  }
      
 
}
