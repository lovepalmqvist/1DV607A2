package model;

import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import model.interfaces.ContractStateListener;
import model.modeltypes.Email;
import model.modeltypes.Name;
import model.modeltypes.PhoneNumber;
import model.persistence.HardCodedData;

/**
 * Club class.
 */
public class Club {
  private ArrayList<Member> members = new ArrayList<Member>();
  private Time time = new Time();
  private ArrayList<Contract> contracts = new ArrayList<Contract>();
  private Set<String> usedIds = new HashSet<>();


  /**
   * Club constructor.
   */
  public Club() {
    HardCodedData data = new HardCodedData();
    data.loadData();
    members = data.getMembers();
  }

  @SuppressFBWarnings(value = "EI_EXPOSE_REP", justification = "We want to access all the members in the club.")
  public Iterable<Member> getMembers() {
    return members;
  }

  /**
   * Get all loanable items for a specific member.
   */
  public ArrayList<Item> getAllLoanableItems(Member searcher) {
    ArrayList<Item> itemsToReturn = new ArrayList<Item>();
    for (Member member : members) {
      for (Item item : member.getItem()) {
        if (!item.getOwner().equals(searcher)) {
          itemsToReturn.add(item);
        }
      }
    }
    return itemsToReturn;
  } 


  public Integer getMemberAmount() {
    return members.size();
  }

  public void delete(Member memberToDelete) {
    members.remove(memberToDelete);
  }

  /**
   * Add member.
   */
  
  public void addMember(Name name, Email email, PhoneNumber phoneNumber) {
    if (!isUniqueEmail(email)) {
      throw new IllegalArgumentException("Email must be unique.");
    }
    if (!isUniquePhone(phoneNumber)) {
      throw new IllegalArgumentException("Phone number must be unique.");
    }
    members.add(new Member(generateUniqueId(), name, email, phoneNumber, getTime()));
  }

  /**
   * Checks is the Email is usnique.
   */
  public boolean isUniqueEmail(Email email) {            
    for (Member member : members) {
      if (member.getEmail().getEmailAsString().equalsIgnoreCase(email.getEmailAsString())) {
        return false;
      }
    }

    return true;
  }

  /**
   * Checks so that the phone numbers are unique.
   */
  public boolean isUniquePhone(PhoneNumber phone) {
    for (Member member : members) {
      if (phone != null && member.getPhoneNumber().getPhoneNumberAsString()
          .equalsIgnoreCase(phone.getPhoneNumberAsString())) {
        return false;
      }
    }

    return true;
  }

  /**
   * Get all dates which item is to be booked.
   */
  public ArrayList<Integer> datesToBook(Integer start, Integer end) {
    ArrayList<Integer> datesToBook = new ArrayList<Integer>();
    for (int i = start; i <= end; i++) {
      datesToBook.add(i);
    }
    return datesToBook;
  }

  /**
   * Start contract method.
   */
  public Contract startContract(Member lender, Member borrower, Item item, Integer startDate, Integer endDate,
      ContractStateListener listener) {
    boolean active;
    ArrayList<Integer> datesToBook = datesToBook(startDate, endDate);

    if (startDate > time.getCurrentDay()) {
      active = false;
    } else {
      active = true;
    }

    Contract newContract = new Contract(item, borrower, lender, startDate, endDate, datesToBook, active, time,
        listener);

    contracts.add(newContract);
    lender.addContract(newContract);
    borrower.addContract(newContract);
    item.addContract(newContract);
    time.addConctract(newContract);

    return newContract;
  }

  public Integer getTime() {
    return time.getCurrentDay();
  }

  protected String generateUniqueId() {
    String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    SecureRandom random = new SecureRandom();
    StringBuilder uniqueId = new StringBuilder();

    do {
      uniqueId.setLength(0);  // Clear the StringBuilder
      for (int i = 0; i < 6; i++) {
        uniqueId.append(characters.charAt(random.nextInt(characters.length())));
      }
    } while (usedIds.contains(uniqueId.toString()));  // Check for uniqueness

    usedIds.add(uniqueId.toString());
    return uniqueId.toString();
  }

  public void advanceDay() {
    time.advanceDay();
  }

  /**
   * Get affordable items for slected borrower.
   */
  public ArrayList<Item> getAffordableItems(Member selectedBorrower) {
    ArrayList<Item> items = getAllLoanableItems(selectedBorrower);
    ArrayList<Item> affordableItems = new ArrayList<Item>();

    for (Item item : items) {
      if (item.getCost() < selectedBorrower.getCredits()) {
        affordableItems.add(item);
      }      
    }
    return affordableItems;
  }

  /**
   * Check if borrower has enough credits.
   */
  public boolean enoughCredits(int startTime, int endTime, Item selectItem, Member selectedBorrower) {
    if ((endTime - startTime) * selectItem.getCost() > selectedBorrower.getCredits()) {
      return false;
    } else {
      return true;
    }
  }
}
