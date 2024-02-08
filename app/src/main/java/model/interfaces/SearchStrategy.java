package model.interfaces;

import java.util.ArrayList;
import model.Item;

/**
 * SearchStrategy interface.
 */
public interface SearchStrategy {
  ArrayList<Item> search(ArrayList<Item> items);



}
