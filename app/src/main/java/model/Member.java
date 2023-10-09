package model;

import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.util.ArrayList;
import model.enums.ItemType;
import model.interfaces.Selectable;
import model.modeltypes.Credits;
import model.modeltypes.Email;
import model.modeltypes.ItemName;
import model.modeltypes.Name;
import model.modeltypes.PhoneNumber;
import model.modeltypes.ShortDescription;

/**
 * Member class, implements Selectable interface.
 */
public class Member implements Selectable {
  private String id;
  private Name name;
  private Email email;
  private PhoneNumber phoneNumber;
  private Integer creationDate;
  private Credits credits;
  private Double itemCreationReward = 100.0;
  private ArrayList<Item> items = new ArrayList<>();
  private ArrayList<Contract> contracts = new ArrayList<>();

  /**
   * Member constructor.
   */
  public Member(String id, Name name, Email email, PhoneNumber phoneNumber, Integer time) {
    // Must be unique.
    this.id = id;
    setName(name);
    setPhoneNumber(phoneNumber);
    setEmail(email);
    this.credits = new Credits();
    this.creationDate = time;
  }

  @SuppressFBWarnings(value = "EI_EXPOSE_REP", justification = "We want this.")
  public Iterable<Item> getItem() {
    return items;
  }

  /**
   * Generate full member info.
   */
  public String generateFullMemberInfo() {
    StringBuilder sb = new StringBuilder();
    sb.append("Member ID: ").append(id).append("\n");
    sb.append("Name: ").append(name.getFirstAndLastName()).append("\n");
    sb.append("Email: ").append(email.getEmailAsString()).append("\n");
    sb.append("Phone: ").append(phoneNumber.getPhoneNumberAsString()).append("\n");
    sb.append("Credits: ").append(credits.getCreditAsDouble()).append("\n");
    sb.append("Items for lending: ").append(getItem().spliterator().getExactSizeIfKnown()).append("\n");
    sb.append("Active contracts: ").append(contracts.size());
    return sb.toString();
  }

  public Integer getAmountOfItems() {
    return items.size();
  }

  public void modifyName(Name name) {
    setName(name);
  }

  public void modifyEmail(Email email) {
    setEmail(email);
  }

  public void modifyPhoneNumber(PhoneNumber phoneNumber) {
    setPhoneNumber(phoneNumber);
  }

  private void setName(Name name) {
    this.name = name;
  }

  public String getId() {
    return id;
  }

  public PhoneNumber getPhoneNumber() {
    return phoneNumber;
  }

  public Integer getCreationDate() {
    return creationDate;
  }

  public Name getName() {
    return name;
  }

  public String getObjectName() {
    return name.getFirstAndLastName();
  }

  public Email getEmail() {
    return email;
  }

  /**
   * Deletes an item, also ends the contract if its in one.
   */
  public void deleteItem(Item item) {
    item.getContracts().forEach(contract -> contract.endContract());
    items.remove(item);
    
  }

  private void setPhoneNumber(PhoneNumber phoneNumber) {
    this.phoneNumber = phoneNumber;
  }

  public void addContract(Contract contract) {
    contracts.add(contract);
  }

  /**
   * Adds item to member.
   */
  public void addItem(Item newItem) {
    items.add(newItem);
    addCredits(itemCreationReward);
  }

  public void addCredits(Double addCredits) {
    credits.addCredits(addCredits);
  }


  private void setEmail(Email email) {
    this.email = email;
  }

  public Double getCredits() {
    return credits.getCreditAsDouble();
  }

  public void deductCredits(Double cost) {
    credits.deductCredits(cost);
  }

  /**
   * Checks if borrowing.
   */
  public boolean isBorrowing() {
    for (Contract contract : contracts) {
      if (contract.getBorrower().equals(this) && contract.isActive()) {
        return true;
      }
    }
    return false;
  }

  public ArrayList<Contract> getContracts() {
    return new ArrayList<>(contracts);
  }

  public void createItem(ItemName name, Double costPerDay, ItemType type, ShortDescription shortDesc, 
      Member owner, Integer time) {
    Item item = new Item(name, costPerDay, type, shortDesc, owner, time);
    addItem(item);
  }
}
