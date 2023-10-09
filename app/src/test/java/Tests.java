/*
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import model.Club;
import model.Contract;
import model.Item;
import model.Member;
import model.Time;
import model.modeltypes.Email;
import model.modeltypes.Name;
import model.modeltypes.PhoneNumber;
import org.junit.jupiter.api.Test;

public class Tests {

  // 5.1.1
  @Test
  public void testAtLeastThreeMembers() {
    Club club = new Club();
    int numMembers = club.getMemberAmount();
    assertTrue(numMembers >= 3);
  }

  // This test fails 5.1.2!
  @Test
  public void testMemberM1() {
    // Check that member M1 has 500 credits and two items for lending
    Club club = new Club();
    Member m1 = null;
    for (Member member : club.getMembers()) {
      if (member.getId().equals("M1")) {
        m1 = member;
        break;
      }
    }
    assertNotNull(m1);
    assertEquals(500, m1.getCredits());
    assertEquals(2, club.getAllLoanableItems(m1).size());
    Item i1 = club.getAllLoanableItems(m1).get(0);
    Item i2 = club.getAllLoanableItems(m1).get(1);
    assertEquals("Item1", i1.getName());
    assertEquals(50, i1.getCost());
    assertEquals("Item2", i2.getName());
    assertEquals(10, i2.getCost());
  }

  // This test fails 5.1.2!
  @Test
  public void testMemberM2() {
    // Check that member M2 has 100 credits and no items for lending
    Member m2 = Member.getMemberById("M2");
    assertNotNull(m2);
    assertEquals(100, m2.getCredits());
    assertTrue(m2.getItemsForLending().isEmpty());
  }

  // This test fails 5.1.4!
  @Test
  public void testMemberM3() {
    // Check that member M3 has an active lending contract for I2
    Member m3 = Member.getMemberById("M3");
    assertNotNull(m3);
    assertEquals(100, m3.getCredits());
    assertEquals(1, m3.getActiveContracts().size());
    Contract contract = m3.getActiveContracts().get(0);
    assertEquals("I2", contract.getItemId());
    assertEquals(5, contract.getStartDate());
    assertEquals(7, contract.getEndDate());
  }

  // this test works 1.1
  @Test
  public void testCreateMember() {
    Time time = new Time();
    Member member = new Member("M4", new Name("Allan", "Turing"), new Email("allan@enigma.com"),
        new PhoneNumber("123456"), time.getCurrentDay());
    assertNotNull(member);
    assertEquals("M4", member.getId());
    assertEquals("Allan", member.getName().getFirstName());
    assertEquals("Turing", member.getName().getLastName());
    assertEquals("allan@enigma.com", member.getEmail().getEmailAsString());
    assertEquals("123456", member.getPhoneNumber().getPhoneNumberAsString());
    assertEquals(0, member.getCredits());
    assertEquals(0, member.getItem().spliterator().getExactSizeIfKnown());
    // Get the size of the item ArrayList manually
    int itemCount = 0;
    for (Item item : member.getItem()) {
      itemCount++;
    }
    assertEquals(0, itemCount);
    assertEquals(0, member.getContracts().size());
    // Check that the member is created correctly with an ID according to the
    // requirements
    String expectedId = "M4";
    assertEquals(expectedId, member.getId());

    // Generate the full member information string
    String fullMemberInfo = "Member ID: " + member.getId() + "\nName: " + member.getName().getFirstAndLastName()
        + "\nEmail: " + member.getEmail().getEmailAsString() + "\nPhone: "
        + member.getPhoneNumber().getPhoneNumberAsString() + "\nCredits: " + member.getCredits()
        + "\nItems for lending: " + member.getItem().spliterator().getExactSizeIfKnown()
        + "\nActive contracts: " + member.getContracts().size();
    assertEquals(fullMemberInfo, member.generateFullMemberInfo());
  }

  // test 1.2, all of them (not done) -- name problem --
  @Test
  public void testCreateMembers() {
    // Create a new member with name "Allan", email "allan@enigma.com",
    // and phone number "123456"
    Time time = new Time();
    Member member1 = new Member("Member1", new Name("Allan", "Allan"), new Email("allan@enigma.com"),
        new PhoneNumber("123456"), time.getCurrentDay());
    assertNotNull(member1);
    assertEquals("Member1", member1.getId());
    assertEquals("Allan", member1.getName().getFirstName());
    assertEquals("Allan", member1.getName().getLastName());
    assertEquals("allan@enigma.com", member1.getEmail().getEmailAsString());
    assertEquals("123456", member1.getPhoneNumber().getPhoneNumberAsString());
    assertEquals(0, member1.getCredits());
    assertEquals(0, ((ArrayList<Item>) member1.getItem()).size());
    assertEquals(0, member1.getContracts().size());

    // Check that the member is created correctly with an ID according to the
    // requirements
    String expectedInfo1 = "Member ID: Member1\nName: Allan \nEmail: allan@enigma.com
    \nPhone: 123456\nCredits: 0\nItems for lending: 0\nActive contracts: 0";
    assertEquals(expectedInfo1, member1.generateFullMemberInfo());

    // Create a new member with name "Turing", email "allan@enigma.com",
    // and phone number "123"
    Member member2 = new Member("Member2", new Name("Turing", "Turing"), new Email("allan@enigma.com"),
        new PhoneNumber("123"), time.getCurrentDay());
    assertNull(member2);

    // Create a new member with name "Turing", email "turing@enigma.com",
    // and phone number "123456"
    Member member3 = new Member("Member3", new Name("Turing", "Turing"), new Email("turing@enigma.com"),
        new PhoneNumber("123456"), time.getCurrentDay());
    assertNotNull(member3);
    assertEquals("Member3", member3.getId());
    assertEquals("Turing", member3.getName().getFirstName());
    assertEquals("", member3.getName().getLastName());
    assertEquals("turing@enigma.com", member3.getEmail().getEmailAsString());
    assertEquals("123456", member3.getPhoneNumber().getPhoneNumberAsString());
    assertEquals(0, member3.getCredits());
    assertEquals(0, member3.getItem().spliterator().getExactSizeIfKnown());
    assertEquals(0, member3.getContracts().size());

    // Check that the member is created correctly with an ID according to the
    // requirements
    String expectedInfo3 = "Member ID: Member3\nName: Turing \nEmail: turing@enigma.com
    \nPhone: 123456\nCredits: 0\nItems for lending: 0\nActive contracts: 0";
    assertEquals(expectedInfo3, member3.generateFullMemberInfo());

    // Create a new member with name "Turing", email "turing@enigma.com",
    // and phone number "123"
    Member member4 = new Member("Member4", new Name("Turing", ""), new Email("turing@enigma.com"),
        new PhoneNumber("123"), time.getCurrentDay());
    assertNotNull(member4);
    assertEquals("Member4", member4.getId());
    assertEquals("Turing", member4.getName().getFirstName());
    assertEquals("", member4.getName().getLastName());
    assertEquals("turing@enigma.com", member4.getEmail().getEmailAsString());
    assertEquals("123", member4.getPhoneNumber().getPhoneNumberAsString());
    assertEquals(0, member4.getCredits());
    assertEquals(0, member4.getItem().spliterator().getExactSizeIfKnown());
    assertEquals(0, member4.getContracts().size());

    // Check that the member is created correctly with an ID according to the
    // requirements
    String expectedInfo4 = "Member ID: Member4\nName: Turing \nEmail: turing@enigma.com
    \nPhone: 123\nCredits: 0\nItems for lending: 0\nActive contracts: 0";
    assertEquals(expectedInfo4, member4.generateFullMemberInfo());
  }

  // 1.3 (not donee)
  @Test
  public void testCreateAndDeleteMember() {
    // Create a new member with name "Allan", email "allan@enigma.com",
    // and phone number "123456"
    Time time = new Time();
    Member member = new Member("M5", new Name("Allan", "Turing"), new Email("allan@enigma.com"),
        new PhoneNumber("123456"), time.getCurrentDay());
    assertNotNull(member);
    assertEquals("M5", member.getId());
    assertEquals("Allan", member.getName().getFirstName());
    assertEquals("Turing", member.getName().getLastName());
    assertEquals("allan@enigma.com", member.getEmail().getEmailAsString());
    assertEquals("123456", member.getPhoneNumber().getPhoneNumberAsString());
    assertEquals(0, member.getCredits());
    assertEquals(0, member.getItem().spliterator().getExactSizeIfKnown());
    assertEquals(0, member.getContracts().size());

    // Check that the member is created correctly with an ID according to the
    // requirements
    String expectedInfo5 = "Member ID: M5\nName: Allan Turing\nEmail: allan@enigma.com
    \nPhone: 123456\nCredits: 0.0\nItems for lending: 0\nActive contracts: 0";
    assertEquals(expectedInfo5, member.generateFullMemberInfo());

    // Delete the member
    Club memberRegistry = new Club();
    memberRegistry.delete(member);
    List<Member> membersList = new ArrayList<Member>();
    for (Member m : memberRegistry.getMembers()) {
      membersList.add(m);
    }
    assertFalse(membersList.contains(member));

    // Create a new member with the same information
    Member member2 = new Member("M6", new Name("Allan", "Turing"), new Email("allan@enigma.com"),
        new PhoneNumber("123456"), time.getCurrentDay());
    assertNotNull(member2);
    assertEquals("M6", member2.getId());
    assertEquals("Allan", member2.getName().getFirstName());
    assertEquals("Turing", member2.getName().getLastName());
    assertEquals("allan@enigma.com", member2.getEmail().getEmailAsString());
    assertEquals("123456", member2.getPhoneNumber().getPhoneNumberAsString());
    assertEquals(0, member2.getCredits());
    assertEquals(0, member2.getItem().spliterator().getExactSizeIfKnown());
    assertEquals(0, member2.getContracts().size());

    // Check that the member is created correctly with an ID according to the
    // requirements
    String expectedInfo6 = "Member ID: M6\nName: Allan\nEmail: allan@enigma.com
    \nPhone: 123456\nCredits: 0\nItems for lending: 0\nActive contracts: 0";
    assertEquals(expectedInfo6, member2.generateFullMemberInfo());
  }
}
*/
