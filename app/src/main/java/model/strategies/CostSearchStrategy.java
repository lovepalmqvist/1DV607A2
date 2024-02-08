package model.strategies;

import model.Item;

/**
 * CostSearchStrategy class.
 */
public class CostSearchStrategy extends SearchParent {
  private int maxPrice;
  

  public CostSearchStrategy(int maxPrice) {
    this.maxPrice = maxPrice;
  }

  @Override
  public boolean query(Item item) {
    return (item.getCost() <= maxPrice);
  }
}
