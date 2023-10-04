package model;

import java.util.ArrayList;
import model.interfaces.Observering;

/**
 * .
 */
public class Contract implements Observering {
  private int contractState;
  private Item item;
  private Member borrower;
  private Member lender;
  private Integer startDate;
  private Double costPerDay;
  private Integer endDate;
  private boolean isActive;

  /**
   * .
   */
  public Contract(Item item, Member borrower, Member lender, Integer startDate,
      Integer endDate, ArrayList<Integer> daysLoanded, boolean isActive) {
    setLender(lender);
    setBorrower(borrower);
    setItem(item);
    setStartDate(startDate);
    setEndDate(endDate);
    setCostPerDay(item.getCost());
    item.loanOut(borrower, daysLoanded);
  }

  /**
   * .
   */
  public void update(int state) {
    System.out.println("tjooo");
    this.contractState = state;

    if(state == startDate) {
      isActive = true;
    }

    if (isActive == true && this.contractState >= startDate) {
      borrower.deductCredits(costPerDay);
      lender.addCredits(costPerDay);
    }
    if (contractState == endDate) {
      item.endLoan();
      isActive = false;      
    }
  }

  public void setIsActive(boolean trueOrFalse) {
    isActive = trueOrFalse;
  }

  private void setCostPerDay(Double costPerDay) {
    this.costPerDay = costPerDay;
  }
  

  private void setStartDate(Integer startDate) {
    this.startDate = startDate;
  }

  private void setEndDate(Integer enddate) {
    this.endDate = enddate;
  }

  private void setItem(Item item) {
    this.item = item;
  }

  private void setBorrower(Member borrower) {
    this.borrower = borrower;
  }
  
  private void setLender(Member lender) {
    this.lender = lender;
  }

  public Member getBorrower() {
    return borrower;
  }

  public Item getItem() {
    return item;
  }

  public Member getLender() {
    return lender;
  }

  public Integer getDays() {
    return endDate - startDate;
  }

  public Integer getStartDate() {
    return startDate;
  }

  public Integer getEndDate() {
    return endDate;
  }

  public boolean isActive() {
    return isActive;
  }

  public Double getCostPerDay() {
    return costPerDay;
  }
}
