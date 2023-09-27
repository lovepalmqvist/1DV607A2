package model;

import java.util.ArrayList;
import model.modeltypes.Email;
import model.modeltypes.ItemType;
import model.modeltypes.Name;
import model.modeltypes.PhoneNumber;

/**
 * .
 */
public class Club {
  private ArrayList<Member> members = new ArrayList<Member>();

  public Iterable<Member> getMembers() {
    return members;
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

    members.add(new Member(getUniqueId(), name, email, phoneNumber));
  }

  public void addItemIndex(Integer index, String itemName, 
      Integer costPerDay, ItemType type, String shortDesc) {
    members.get(index).addItem(itemName,  costPerDay,  type, shortDesc);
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
  

  private String getUniqueId() {
    String id;
    boolean idTaken = false;
    do {
      // Create a random alphanumeric string of length 6.
      StringBuilder sb = new StringBuilder();
      for (int i = 0; i < 6; i++) {
        int rand = (int) (Math.random() * 36);
        char c = (rand < 10) ? (char) ('0' + rand) : (char) ('a' + rand - 10);
        sb.append(c);
      }
      // Append the alphanumeric ID.
      id = sb.toString();
      
      // Check if the ID is taken.
      for (Member member : members) {
        if (member.getId().equals(id)) {
          idTaken = true;
          break;
        }
      }
      // If the ID is taken, generate a new one.
    } while (idTaken);
    return id;
  }
}
