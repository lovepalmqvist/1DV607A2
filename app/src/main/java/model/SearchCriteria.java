package model;

/**
 * SearchCriteria class.
 */
public class SearchCriteria {
  private String name;
  private Integer maxPrice;

  public void setName(String name) {
    this.name = name;
  }

  public String getName() {
    return name;
  }

  public void setMaxPrice(Integer maxPrice) {
    this.maxPrice = maxPrice;
  }

  public Integer getMaxPrice() {
    return maxPrice;
  }
}