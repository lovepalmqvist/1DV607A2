package model.strategies;

import java.util.ArrayList;
import model.Item;
import model.SearchCriteria;
import model.interfaces.SearchStrategy;

/**
 * NameSearchStrategy class.
 */
public class NameSearchStrategy implements SearchStrategy {

  @Override
  public ArrayList<Item> search(ArrayList<Item> items, SearchCriteria criteria) {
    ArrayList<Item> results = new ArrayList<>();
    for (Item item : items) {
      if (item.getName().getItemNameAsString().toLowerCase().contains(criteria.getName().toLowerCase())) {
        results.add(item);
      }
    }
    return results;
  }
}