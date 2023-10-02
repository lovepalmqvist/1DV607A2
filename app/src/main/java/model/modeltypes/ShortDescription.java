package model.modeltypes;

/**
 * Class for short description.
 */
public class ShortDescription {
  private String description;

  public ShortDescription(String description) {
    validateItemName(description);
  }

  private void validateItemName(String description) {
    if (description.length() < 15) {
      throw new IllegalArgumentException("The description must be over 15 characters long.");
    }
    this.description = description;
  }

  public String getDescriptionAsString() {
    return description;
  }
    
}
