public interface BagInterface<T> {

  public int getCurrentSize();          //done

  public boolean isEmpty();             //done

  public boolean add (T newEntry);      //done

  public T remove();                    //done            

  public boolean remove(T anEntry);     //done

  public void clear();                  //done

  public int getFrequencyOf(T anEntry); //done

  public boolean contains(T anEntry);   //done

  public T[] toArray();                 //done

  
} 