package model.strategies;

import java.util.ArrayList;
import model.Item;
import model.interfaces.SearchStrategy;

/**
 * NameSearchStrategy class.
 */
public class NameSearchStrategy implements SearchStrategy {
  private String name;

  public NameSearchStrategy(String name) {
    this.name = name;
  }

  @Override
  public ArrayList<Item> search(ArrayList<Item> items) {
    ArrayList<Item> results = new ArrayList<>();
    for (Item item : items) {
      if (item.getName().getItemNameAsString().toLowerCase().contains(name.toLowerCase())) {
        results.add(item);
      }
    }
    return results;
  }
}