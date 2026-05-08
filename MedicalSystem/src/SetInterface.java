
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
public interface SetInterface<T> {
    public boolean insert(T newEntry); //done
    public boolean remove(int targetEntry);
    public boolean contain(int element); //done
    public Iterator<T> getIterator();
   public void addAll(LinkedSet set);

//    public void removeAll(T removeSet);
//    public void difference();
//    public void subset(T set);
}
