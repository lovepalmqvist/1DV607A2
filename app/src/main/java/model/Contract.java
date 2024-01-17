package model;

import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.util.ArrayList;
import model.interfaces.ContractStateListener;
import model.interfaces.Observering;

/**
 * Contract class, implements Observering.
 */
public class Contract implements Observering {
  private Item item;
  private Member borrower;
  private Member lender;
  private Integer startDate;
  private Double costPerDay;
  private Integer endDate;
  private boolean isActive;
  private boolean cancelled = false;
  private ContractStateListener stateListener;

  /**
   * Contract constructor.
   */
  public Contract(Item item, Member borrower, Member lender, Integer startDate,
      Integer endDate, ArrayList<Integer> daysLoanded, boolean isActive, Time time, ContractStateListener listener) {
    setStateListener(listener);
    setLender(lender);
    setBorrower(borrower);
    setItem(item);
    setStartDate(startDate);
    setEndDate(endDate);
    setCostPerDay(item.getCost());
    item.loanOut(borrower, daysLoanded);
    if (startDate == time.getCurrentDay()) {
      this.isActive = true;
    } else {
      this.isActive = false;
    }
    if (isActive && stateListener != null) {
      stateListener.onContractStateChanged(this);
    }
  }

  public void setStateListener(ContractStateListener listener) {
    this.stateListener = listener;
  }

  /**
   * Update method for observer.
   */
  public void update(int state) {

    if (cancelled) {
      return;
    }
    if (borrower == null || lender == null || item == null) {
      return;
    }

    boolean previousActiveState = isActive;
    if (state == startDate) {
      isActive = true;
    }

    if (state == endDate) {
      item.endLoan();
      isActive = false;
    }

    if ((previousActiveState != isActive) && stateListener != null) {
      stateListener.onContractStateChanged(this);
    }

    if (isActive && state > startDate) {
      borrower.deductCredits(costPerDay);
      lender.addCredits(costPerDay);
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

  @SuppressFBWarnings(value = "EI_EXPOSE_REP", justification = "We want to access who is the borrower.")
  public Member getBorrower() {
    return borrower;
  }

  @SuppressFBWarnings(value = "EI_EXPOSE_REP", justification = "We want to know which item is being loaned.")
  public Item getItem() {
    return item;
  }

  @SuppressFBWarnings(value = "EI_EXPOSE_REP", justification = "We want to access who is the lender.")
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

  public boolean cancelledState() {
    return cancelled;
  }

  public boolean isActive() {
    return isActive;
  }

  public Double getCostPerDay() {
    return costPerDay;
  }

  public void endContract() {
    isActive = false;
    cancelled = true;
  }
}
