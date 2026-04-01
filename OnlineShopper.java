import java.util.Arrays;

public class OnlineShopper {

  public static void main(String[] args) {

    BagInterface<Item> shoppingCart = new LinkedBag<>();

    shoppingCart.add(new Item("Computer 1", 1000));
    shoppingCart.add(new Item("Computer 2", 1000));
    shoppingCart.add(new Item("Computer 3", 1000));
    
    System.out.println(Arrays.toString(shoppingCart.toArray()));
    System.out.println(shoppingCart.getCurrentSize());

    shoppingCart.remove(new Item("Computer 3", 1000));

    System.out.println(Arrays.toString(shoppingCart.toArray()));
    System.out.println(shoppingCart.getCurrentSize());

    shoppingCart.add(new Item("Computer 1", 1000));

    System.out.println(Arrays.toString(shoppingCart.toArray()));
    System.out.println(shoppingCart.getCurrentSize());

    System.out.println("Computer 1: " + shoppingCart.getFrequencyOf(new Item("Computer 1", 1000)));



 
    
    
  }
}