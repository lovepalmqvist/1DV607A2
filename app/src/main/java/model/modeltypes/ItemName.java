package model.modeltypes;

/**
 * Class for the items names.
 */
public class ItemName {
  private String itemName;
  
  public ItemName(String itemName) {
    validateItemName(itemName);
  }
  
  private void validateItemName(String itemName) {
    if (itemName.length() < 4) {
      throw new IllegalArgumentException("Item name must be at least 4 characters long.");
    }
    this.itemName = itemName;
  }

  public String getItemNameAsString() {
    return itemName;
  }
}
