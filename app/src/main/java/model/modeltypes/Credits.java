package model.modeltypes;

public class Credits {
  private Integer credits;

  public Credits(Integer credits) {
    validateCredits(credits);
  }
  private void validateCredits(Integer credits) {
    if (credits < 0) {
      throw new IllegalArgumentException("Credits must be positive.");
    }
    this.credits = credits;
  }
}
