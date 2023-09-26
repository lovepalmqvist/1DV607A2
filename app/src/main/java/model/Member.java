package model;

import java.time.LocalDate;
import java.util.ArrayList;
import model.modeltypes.Email;
import model.modeltypes.ItemType;
import model.modeltypes.Name;
import model.modeltypes.PhoneNumber;

/**
 * .
 */
public class Member {
  private String id;
  private Name name;
  private Email email;
  private PhoneNumber phoneNumber;
  private LocalDate creationDate;
  private Integer credits = 0;
  private ArrayList<Item> items = new ArrayList<>();

  /**
   * .
   */
  public Member(String id, Name name, Email email, PhoneNumber phoneNumber) {
    // Must be unique.
    this.id = id;
    setName(name);
    setPhoneNumber(phoneNumber);
    setEmail(email);
    this.creationDate = LocalDate.now();
  }

  public String getId() {
    return id;
  }

  public PhoneNumber getPhoneNumber() {
    return phoneNumber;
  }

  public LocalDate getCreationDate() {
    return creationDate;
  }

  public Name getName() {
    return name;
  }

  public Email getEmail() {
    return email;
  }

  private void setName(Name name2) {
    this.name = name2;
  }

  private void setPhoneNumber(PhoneNumber phoneNumber2) {
    this.phoneNumber = phoneNumber2;
  }

  public void addItem(String itemName, Integer costPerDay, ItemType type, String shortDesc) {
    Item newItem = new Item(itemName, costPerDay, type, shortDesc, this);
    items.add(newItem);

    addCredits(100);
  }

  private void addCredits(Integer addCredits) {
    this.credits = addCredits;
  }


  private void setEmail(Email email2) {

    // Convert email to lowercase.
    this.email = email2;
  }
}
