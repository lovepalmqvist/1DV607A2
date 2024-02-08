package model;

import java.util.ArrayList;
import model.interfaces.SearchStrategy;

/**
 * Context class.
 */
public class Context {
  private ArrayList<Item> items;
  private SearchStrategy strategy;

  public Context(ArrayList<Item> items) {
    this.items = items;
  }

  public void setStrategy(SearchStrategy strategy) {
    this.strategy = strategy;
  }

  public ArrayList<Item> search(SearchCriteria criteria) {
    return strategy.search(items, criteria);
  }

}
