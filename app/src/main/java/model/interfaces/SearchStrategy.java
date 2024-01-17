package model.interfaces;

import java.util.ArrayList;
import model.Item;

/**
 * SearchStrategy interface.
 */
public interface SearchStrategy<T> {
  ArrayList<Item> search(T query, ArrayList<Item> items);

}
