package model.strategies;

import java.util.ArrayList;
import model.Item;
import model.SearchCriteria;
import model.interfaces.SearchStrategy;

/**
 * CostSearchStrategy class.
 */
public class CostSearchStrategy implements SearchStrategy {

  @Override
  public ArrayList<Item> search(ArrayList<Item> items, SearchCriteria criteria) {
    ArrayList<Item> results = new ArrayList<>();
    for (Item item : items) {
      if (item.getCost() <= criteria.getMaxPrice()) {
        results.add(item);
      }
    }
    return results;
  }
}
