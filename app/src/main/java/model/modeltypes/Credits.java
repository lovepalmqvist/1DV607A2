package model.modeltypes;

/**
 * Credits class.
 */
public class Credits {
  private Double credits;

  public Credits() {
    this.credits = 0.00;
  }

  private void validateCredits(Double credits) {
    if (credits < 0) {
      throw new IllegalArgumentException("Credits must be positive.");
    }
    this.credits = credits;
  }
  
  public Double getCreditAsDouble() {
    return credits;
  }

  /**
   * add Credits.
   */
  public void addCredits(Double credits) {
    System.out.println("Hasdsadas");
    this.credits += credits;
    validateCredits(this.credits);
  }


  /**
   * deduct Credits.
   */
  public void deductCredits(Double credits) {
    System.out.println("Hej");
    this.credits -= credits;
    validateCredits(this.credits);
  }
}
