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
    // Person 1
    Name person1Name = new Name("Greger", "Adamsson");
    Email person1Email = new Email("Greger@Adamsson.se");
    PhoneNumber person1Number = new PhoneNumber("+11111111");
    members.add(new Member(generateUniqueId(), person1Name, person1Email, person1Number, getTime()));
    // Person 2
    Name person2Name = new Name("Peter", "Bertsson");
    Email person2Email = new Email("Peter@Bertsson.se");
    PhoneNumber person2Number = new PhoneNumber("+22222222");
    members.add(new Member(generateUniqueId(), person2Name, person2Email, person2Number, getTime()));
    // Person 3
    Name person3Name = new Name("Stig", "Hermansson");
    Email person3Email = new Email("Stig@Hermansson.se");
    PhoneNumber person3Number = new PhoneNumber("+333333333");
    members.add(new Member(generateUniqueId(), person3Name, person3Email, person3Number, getTime()));
    // Person 4
    Name person4Name = new Name("Kurt", "Vonnegut");
    Email person4Email = new Email("Kurt@Vonnegut.se");
    PhoneNumber person4Number = new PhoneNumber("+444444444");
    members.add(new Member(generateUniqueId(), person4Name, person4Email, person4Number, getTime()));
    // Item 1
    ItemName item1Name = new ItemName("Hammer");
    ShortDescription item1Desc = new ShortDescription("A hammer is used for hammering nails into wood");
    ItemType item1Type = ItemType.Tool;
    Member item1Owner = members.get(0);
    item1Owner.addItem(new Item(item1Name, 10.0, item1Type, item1Desc, item1Owner, getTime()));
    // Item 2
    ItemName item2Name = new ItemName("Diamond Sword");
    ShortDescription item2Desc = new ShortDescription("Perfect weapon to kill zombies with");
    ItemType item2Type = ItemType.Tool;
    Member item2Owner = members.get(1);
    item2Owner.addItem(new Item(item2Name, 50.0, item2Type, item2Desc, item2Owner, getTime()));
    // Item 3
    ItemName item3Name = new ItemName("Small car");
    ShortDescription item3Desc = new ShortDescription("A very small car, perfect for driving on sidewalks");
    ItemType item3Type = ItemType.Vehicle;
    Member item3Owner = members.get(2);
    item3Owner.addItem(new Item(item3Name, 75.0, item3Type, item3Desc, item3Owner, getTime()));
    // Item 4
    ItemName item4Name = new ItemName("Toy car ");
    ShortDescription item4Desc = new ShortDescription("Toy car to distract annoying kids with");
    ItemType item4Type = ItemType.Toy;
    Member item4Owner = members.get(1);
    item4Owner.addItem(new Item(item4Name, 5.0, item4Type, item4Desc, item4Owner, getTime()));
    // Item 5
    ItemName item5Name = new ItemName("Call Of Duty: Modern Warfare 2");
    ShortDescription item5Desc = new ShortDescription("Best game ever made");
    ItemType item5Type = ItemType.Game;
    Member item5Owner = members.get(1);
    item5Owner.addItem(new Item(item5Name, 500.0, item5Type, item5Desc, item5Owner, getTime()));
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
  

  private String generateUniqueId() {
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
