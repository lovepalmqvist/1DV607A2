package model.modeltypes;

public class ShortDescription {
  private String description;
  public ShortDescription(String description) {
      validateItemName(description);
  }
  private void validateItemName(String description) {
      if (description.length() < 15) {
      throw new IllegalArgumentException("Item name must be at least 4 characters long.");
      }
      this.description = description;
  }
    
}
