package model;

/**
 * .
 */

public class Time {
  private int currentDay;

  public Time() {
    this.currentDay = 0;
  }

  public int getCurrentDay() {
    return currentDay;
  }

  public void advanceDay() {
    currentDay++;
  }
  
}
