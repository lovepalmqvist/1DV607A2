package model;

import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import model.enums.ItemType;
import model.modeltypes.Email;
import model.modeltypes.ItemName;
import model.modeltypes.Name;
import model.modeltypes.PhoneNumber;
import model.modeltypes.ShortDescription;
import model.persistence.HardCodedData;
import model.Item;

/**
 * .
 */
public class Club {
  private ArrayList<Member> members = new ArrayList<Member>();
  private Time time = new Time();
  private ArrayList<Contract> contracts = new ArrayList<Contract>();
  private Set<String> usedIds = new HashSet<>();

  /**
   * .
   */
  public Club() {
    // members = new ArrayList<>(members);
    HardCodedData data = new HardCodedData();
    data.loadData();
    members = data.getMembers();
    System.out.println(members);
    // items = data.getItems();

  }

  @SuppressFBWarnings(value = "EI_EXPOSE_REP", justification = "We want this.")
  public Iterable<Member> getMembers() {
    return members;
  }

  

  /**
   * .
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
   * .
   */
  
  public void addMember(Name name, Email email, PhoneNumber phoneNumber) {
    if (!isUniqueEmail(email)) {
      throw new IllegalArgumentException("Email must be unique.");
    }
    // add isUnique.

    members.add(new Member(generateUniqueId(), name, email, phoneNumber, getTime()));
  }

  /**
   * .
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
   * .
   */
  public void startContract(Member lender, Member borrower, Item item, Integer startDate,
      Integer endDate, ArrayList<Integer> datesToBook) {
    boolean active;
    if (startDate > time.getCurrentDay()) {
      active = false;
    } else {
      active = true;
    }
    Contract newContract = new Contract(item, borrower, lender, startDate, endDate, datesToBook, active);

    contracts.add(newContract);
    lender.addContract(newContract);
    borrower.addContract(newContract);
    item.addContract(newContract);
    time.addConctract(newContract);
    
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
}
