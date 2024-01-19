package model;

import java.util.ArrayList;
import model.interfaces.SearchStrategy;

/**
 * Context class.
 */
public class Context<T> {
  private SearchStrategy<T> strategy;

  public void setStrategy(SearchStrategy<T> strategy) {
    this.strategy = strategy;
  }

  public ArrayList<Item> search(T query, ArrayList<Item> items) {
    return strategy.search(query, items);
  }

}
