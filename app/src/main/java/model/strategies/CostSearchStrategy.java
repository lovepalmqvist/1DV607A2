package model.strategies;

import java.util.ArrayList;
import model.Item;
import model.interfaces.SearchStrategy;

/**
 * CostSearchStrategy class.
 */
public class CostSearchStrategy implements SearchStrategy {
  private int maxPrice;
  

  public CostSearchStrategy(int maxPrice) {
    this.maxPrice = maxPrice;
  }

  @Override
  public ArrayList<Item> search(ArrayList<Item> items) {
    ArrayList<Item> results = new ArrayList<>();
    for (Item item : items) {
      if (item.getCost() <= maxPrice) {
        results.add(item);
      }
    }
    return results;
  }
}
