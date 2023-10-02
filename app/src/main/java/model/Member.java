package model;

import java.time.LocalDate;
import java.util.ArrayList;
import model.enums.ItemType;
import model.modeltypes.Email;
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

  public Iterable<Item> getItem() {
    return items;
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

  private void setName(Name name2) {
    this.name = name2;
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

  

  private void setPhoneNumber(PhoneNumber phoneNumber2) {
    this.phoneNumber = phoneNumber2;
  }

  /**
   * Adds item to member.
   */
  public void addItem(Item newItem) {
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

  public Integer getCredits() {
    return credits;
  }

  public ArrayList<Item> getItems() {
    return items;
  }
}
