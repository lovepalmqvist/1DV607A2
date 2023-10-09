package model;

import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.util.ArrayList;
import model.enums.ItemType;
import model.interfaces.Selectable;
import model.modeltypes.ItemName;
import model.modeltypes.ShortDescription;

/**
 * Item class.
 */
public class Item implements Selectable {
  private ShortDescription shortDescription;
  private ItemName name; 
  private Integer creationDate;
  private Double costPerDay;
  private Member owner;
  private ItemType type;
  private ArrayList<Contract> contracts = new ArrayList<>();
  private ArrayList<Integer> bookedDates = new ArrayList<>();
  private Member loanedOut = null;

  /**
   * Item constructor.
   */
  @SuppressFBWarnings(value = "EI_EXPOSE_REP", justification = "We need to have the connection to the members.")
  public Item(ItemName name, Double costPerDay, ItemType type, ShortDescription shortDesc, 
      Member owner, Integer time) {
    setName(name);
    setCostPerDay(costPerDay);
    setShortDesc(shortDesc);
    this.creationDate = time;
    this.owner = owner;
    this.type = type;
  }

  public ArrayList<Contract> getContracts() {
    return new ArrayList<>(contracts);
  }

  @SuppressFBWarnings(value = "EI_EXPOSE_REP", justification = "We need to be able to set the loaner.")
  public void loanOut(Member member, ArrayList<Integer> datesToBook) {
    bookedDates.addAll(datesToBook);
    this.loanedOut = member;
  }

  public void endLoan() {
    this.loanedOut = null;
  }

  public Double getCost() {
    return costPerDay;
  }

  /**
   * Checks loaned out status, available/unavailable.
   */
  public boolean loanOutStatus() {
    if (loanedOut == null) {
      return false;
    }
    return true;
  }

  @SuppressFBWarnings(value = "EI_EXPOSE_REP", justification = "We need to manipulate the loaner.")
  public Member loanedTo() {
    return loanedOut;
  }
  

  private void setName(ItemName name) {
    this.name = name;
  }

  public ItemName getName() {
    return name;
  }

  public String getObjectName() {
    return name.getItemNameAsString();
  }

  @SuppressFBWarnings(value = "EI_EXPOSE_REP", justification = "We need to manipulate the owner.")
  public Member getOwner() {
    return owner;
  }

  public ArrayList<Integer> busyDays() {
    return new ArrayList<>(bookedDates);
  }

  public void addContract(Contract contract) {
    contracts.add(contract);
  }

  private void setShortDesc(ShortDescription shortDesc) {
    this.shortDescription = shortDesc;
  }

  public String getShortDesc() {
    return shortDescription.getDescriptionAsString();
  }

  private void setCostPerDay(Double costPerDay) {
    this.costPerDay = costPerDay;
  }

  public void modifyItemName(ItemName newName) {
    setName(newName);
  }

  public void modifyCost(Double cost) {
    setCostPerDay(cost);
  }

  public void modifyType(ItemType type) {
    this.type = type;
  }

  public void modifyDescription(ShortDescription desc) {
    setShortDesc(desc);
  }

  public String getType() {
    return type.toString();
  }

  public Integer getCreationDate() {
    return creationDate;
  }
}
