package model.strategies;

import java.util.ArrayList;
import model.Item;
import model.interfaces.SearchStrategy;

/**
 * SearchParent class. Abstract class that uses the intended query.
 */
public abstract class SearchParent implements SearchStrategy {
  public abstract boolean query(Item item);

  /**
   * The Search method that uses the strategy queries.
   */
  public ArrayList<Item> search(ArrayList<Item> items) {
    ArrayList<Item> results = new ArrayList<>();
    for (Item item : items) {
      if (query(item)) {
        results.add(item);
      }
    }
    return results;
  }
}
