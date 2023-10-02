package model;

public class Contract {
  private Item item;
  private Member borrower;
  private Member lender;
  private Time startDate;
  private Time endDate;
  //private Integer pricePerDay;

  Contract(Item item, Member borrower, Member lender, Time startDate, Time endDate) {
    setLender(lender);
    setBorrower(borrower);
    setItem(item);
    setStartDate(startDate);
    setEndDate(endDate);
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
}


