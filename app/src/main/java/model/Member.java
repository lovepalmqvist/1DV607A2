package model;

import java.time.LocalDate;
import java.util.ArrayList;

/**
 * .
 */
public class Member {
  private String id;
  private String name;
  private String email;
  private String phoneNumber;
  private LocalDate creationDate;
  private Integer credits = 0;
  private ArrayList<Item> items = new ArrayList<>();

  /**
   * .
   */
  public Member(String id, String name, String email, String phoneNumber) {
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

  public String getPhoneNumber() {
    return phoneNumber;
  }

  public LocalDate getCreationDate() {
    return creationDate;
  }

  public String getName() {
    return name;
  }

  public String getEmail() {
    return email;
  }

  private void setName(String name) {
    if (!(name instanceof String)) {
      throw new IllegalArgumentException("Name must be a string.");
    }

    if (name.length() < 2) {
      throw new IllegalArgumentException("Name must be at least 2 characters long.");
    }       
    this.name = name;
  }

  private void setPhoneNumber(String phoneNumber) {
    if (!(phoneNumber instanceof String)) {
      throw new IllegalArgumentException("Phone number must be a string.");
    }

    if (phoneNumber.length() > 11) {
      throw new IllegalArgumentException("Phone number must be below 12.");
    }

    if (phoneNumber.length() < 7) {
      throw new IllegalArgumentException("Phone number must be above 6");
    }
    this.phoneNumber = phoneNumber;
  }

  public void addItem(String itemName, Integer costPerDay, ItemType type, String shortDesc) {
    Item newItem = new Item(itemName, costPerDay, type, shortDesc, this);
    items.add(newItem);

    addCredits(100);
  }

  private void addCredits(Integer addCredits) {
    this.credits = this.credits;
  }


  private void setEmail(String email) {
    if (!(email instanceof String)) {
      throw new IllegalArgumentException("Email must be a string.");
    }

    if (email.length() < 2) {
      throw new IllegalArgumentException("Email must be at least 2 characters long.");
    }

    if (email.length() > 100) {
      throw new IllegalArgumentException("Email must be at most 100 characters long.");
    }

    if (!email.contains("@")) {
      throw new IllegalArgumentException("Email must contain @.");
    }

    // Convert email to lowercase.
    this.email = email.toLowerCase();
  }
}
