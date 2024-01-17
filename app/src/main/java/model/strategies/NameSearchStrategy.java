package model.strategies;

import java.util.ArrayList;
import model.Item;
import model.interfaces.SearchStrategy;

/**
 * NameSearchStrategy class.
 */
public class NameSearchStrategy implements SearchStrategy<String> {

  @Override
  public ArrayList<Item> search(String query, ArrayList<Item> items) {
    ArrayList<Item> results = new ArrayList<>();
    for (Item item : items) {
      if (item.getName().getItemNameAsString().toLowerCase().contains(query.toLowerCase())) {
        results.add(item);
      }
    }
    return results;
  }
}