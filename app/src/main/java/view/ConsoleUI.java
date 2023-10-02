package view;

import java.util.Iterator;
import java.util.Scanner;
import model.Member;
import model.modeltypes.Email;
import model.modeltypes.ItemType;
import model.modeltypes.Name;
import model.modeltypes.PhoneNumber;

/**
 * The console.
 */
public class ConsoleUi {
  Scanner scanner = new Scanner(System.in);

  public void listMembersByName(Member member) {
    System.out.println(member.getName().getFirstAndLastName()
        + " " + member.getEmail().getEmailAsString());
  }

  public void listMembers(Integer i, Member member) {
    System.out.println(i + ". " + member.getName().getFirstAndLastName());
  }

  public void listMembersByEmail(Member member) {
    System.out.println(member.getEmail() + " " + member.getName());
  }

  /**
   * Shows the main menu.
   */
  public MenuOptions showMemberMenu() {
    System.out.println("\nOptions:");
    System.out.println("1. Add Member");
    System.out.println("2. Delete Member");
    System.out.println("3. View Member Info");
    System.out.println("4. List Members (Simple)");
    System.out.println("5. List Members (Verbose)");
    System.out.println("6. Change Member");
    System.out.print("Enter your choice: ");

    try {
      int choice = scanner.nextInt();
      scanner.nextLine(); // Consume newline character to prevent null return for scanner.
      switch (choice) {
        case 1:
          return MenuOptions.AddMember;
        case 2:
          return MenuOptions.DeleteMember;
        case 3:
          return MenuOptions.ViewMemberInfo;
        case 4:
          return MenuOptions.ListMembersSimple;
        case 5:
          // listMembers(true);
          break;
        case 6:
          return MenuOptions.ChangeMember;
        default:
          System.out.println("Invalid choice. Please enter a valid option.");
          return MenuOptions.Invalid;
      }
    } catch (Exception e) {
      System.out.println(e.getMessage());
    }
    return MenuOptions.Invalid;
  }

  /**
   * Selects the aspect to change.
   */
  public ChangeableAspects changeMemberAspect() {
    System.out.println("\nOptions:");
    System.out.println("1. Change name");
    System.out.println("2. Change phone number");
    System.out.println("3. Change email");

    int choice = 0;

    do {
      try {
        choice = Integer.parseInt(System.console().readLine("Please enter your option:\n"));
      } catch (Exception e) {
        System.out.println("Invalid input:, please enter an integer.");
      }
      if (choice < 1 && choice > 3) {
        System.out.println("Please input an option within the range");
      }
      switch (choice) {
        case 1:
          return ChangeableAspects.Name;
        case 2:
          return ChangeableAspects.PhoneNumber;
        case 3:
          return ChangeableAspects.Email;
        default:
          System.out.println("Invalid choice. Please enter a valid option.");
      }
    } while (choice < 1 || choice > 3 || choice == 0);
    return ChangeableAspects.Invalid;
  }

  /**
   * Gets name input.
   */
  public Name nameInput() {
    String firstName;
    String lastName;
    Name name = null;
    do {
      try {
        firstName = System.console().readLine("\nPlease enter your first name:\n");
        lastName = System.console().readLine("\nPlease enter your last name:\n");
        name = new Name(firstName, lastName);
      } catch (Exception e) {
        System.out.println("Invalid input: " + e.getMessage());
      }
    } while (name == null);

    return name;
  }

  /**
   * .
   */
  public String numberInput() {
    System.out.println("Please enter your phone number");
    scanner.nextLine(); // Consume newline character
    String choice = scanner.nextLine();
    return choice;
    
  }

  /**
   * Gets email input.
   */
  public Email emailInput() {
    String email;
    Email emailObject = null;
    do {
      try {
        email = System.console().readLine("\nPlease enter your email:\n");
        emailObject = new Email(email);
      } catch (Exception e) {
        System.out.println("Invalid input: " + e.getMessage());
      }
    } while (emailObject == null);
    return emailObject;
  }

  /**
   * Gets phone number input.
   */
  public PhoneNumber phoneNumberInput() {
    String phoneNumber;
    PhoneNumber phoneNumberObject = null;
    do {
      try {
        phoneNumber = System.console().readLine("\nPlease enter your phone number:\n");
        phoneNumberObject = new PhoneNumber(phoneNumber);
      } catch (Exception e) {
        System.out.println("Invalid input: " + e.getMessage());
      }
    } while (phoneNumberObject == null);
    return phoneNumberObject;
  }

  /**
   * Selects a member.
   */
  public Member selectMember(Iterable<Member> members) {
    System.out.println("\nPlease select the id to select a member");
    int i = 1;
    int input = 0;
    for (Member member : members) {
      listMembers(i, member);
      i++;
    }

    do {
      try {
        input = Integer.parseInt(System.console().readLine());
      } catch (Exception e) {
        System.out.println("Invalid input:, please enter an integer.");
      }
      if (input < 1 && input > i) {
        System.out.println("Please input an option within the range");
      }
    } while (input < 1 && input > i);

    Iterator<Member> iterator = members.iterator();
    input = input - 1;
    int index = 0;
    Member memberToUse = null;

    while (input < i) {
      memberToUse = iterator.next();

      if (input == index) {
        break;
      }
      index++;
    }

    return memberToUse;
  }

  /**
   * .
   */
  public String whatType(ItemType[] allItemTypes) {
    System.out.println("\nOptions:");
    int i = 1;

    for (ItemType itemType : allItemTypes) {
      System.out.println(i + ". " + itemType);
      i++;
    }
    System.out.print("Enter your choice: ");
    String choice = scanner.nextLine();
    return choice;
  }

  public void emailNotUnique() {
    System.out.println("Email is not unique");
  }

  public void phoneNotUnique() {
    System.out.println("Phone number is not unique");
  }
  public void memberAddedPrint() {
    System.out.println("\n-- New member added successfully! --");
  }
  public void memberChangedNamePrint() {
    System.out.println("\n-- Member name changed successfully! --");
  }
  public void memberChangedEmailPrint() {
    System.out.println("\n-- Member Email changed successfully! --");
  }
  public void memberChangedPhonePrint() {
    System.out.println("\n-- Member Phonenumber changed successfully! --");
  }

}
