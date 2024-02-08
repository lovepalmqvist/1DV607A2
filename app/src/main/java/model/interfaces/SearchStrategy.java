package model.interfaces;

import java.util.ArrayList;
import model.Item;
import model.SearchCriteria;

/**
 * SearchStrategy interface.
 */
public interface SearchStrategy {
  ArrayList<Item> search(ArrayList<Item> items, SearchCriteria searchCriteria);

}
