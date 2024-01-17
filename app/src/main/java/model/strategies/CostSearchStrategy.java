package model.strategies;

import java.util.ArrayList;
import model.Item;
import model.interfaces.SearchStrategy;

/**
 * CostSearchStrategy class.
 */
public class CostSearchStrategy implements SearchStrategy<Double> {

  @Override
  public ArrayList<Item> search(Double query, ArrayList<Item> items) {
    ArrayList<Item> results = new ArrayList<>();
    for (Item item : items) {
      if (item.getCost() <= query) {
        results.add(item);
      }
    }
    return results;
  }
}
