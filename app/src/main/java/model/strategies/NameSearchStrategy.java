package model.strategies;

import model.Item;

/**
 * NameSearchStrategy class.
 */
public class NameSearchStrategy extends SearchParent {
  private String name;

  public NameSearchStrategy(String name) {
    this.name = name;
  }

  @Override
  public boolean query(Item item) {
    return (item.getName().getItemNameAsString().toLowerCase().contains(name.toLowerCase()));
  }


}