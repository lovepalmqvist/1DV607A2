package model.interfaces;

import java.util.ArrayList;

import model.Item;

public interface SearchStrategy<T> {
  ArrayList<Item> search(T query, ArrayList<Item> items);

}
