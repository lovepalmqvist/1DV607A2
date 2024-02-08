package model;

import java.util.ArrayList;
import model.interfaces.SearchStrategy;

/**
 * Context class.
 */
public class Context {
  private SearchStrategy strategy;

  public void setStrategy(SearchStrategy strategy) {
    this.strategy = strategy;
  }

  public ArrayList<Item> search(ArrayList<Item> items) {
    return strategy.search(items);
  }

}
