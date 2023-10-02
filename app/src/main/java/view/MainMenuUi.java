package view;

import java.util.Iterator;
import java.util.Scanner;
import model.Member;
import model.Item;
import model.enums.MenuOptions;
import model.enums.ChangeableAspects;
import model.modeltypes.Email;
import model.modeltypes.ItemName;
import model.enums.ItemType;
import model.modeltypes.Name;
import model.modeltypes.PhoneNumber;
import model.modeltypes.ShortDescription;

/**
 * The console.
 */
public class MainMenuUi {
  Scanner scanner = new Scanner(System.in);

  public void listMembersByName(Member member) {
    System.out.println(member.getName().getFirstAndLastName()
        + " " + member.getEmail().getEmailAsString() + " Nr of Items" + member.getItems().size() +" Credits: " +member.getCredits());
  }

  public void listMembers(Integer i, Member member) {
    System.out.println(i + ". " + member.getName().getFirstAndLastName());
  }

  public void listItems(Integer i, Item item) {
    System.out.println(i + ". " + item.getName());
  }

  public void listMembersByEmail(Member member) {
    System.out.println(member.getEmail() + " " + member.getName());
  }

  public void noMembersPrint() {
    System.out.println("No members available.");
  }

  public ItemType itemType() {
    ItemType itemname = null;

    ItemType[] itemTypes = ItemType.values();
    for (int i = 0; i < itemTypes.length; i++) {
      System.out.println((i + 1) + ". " + itemTypes[i]);
    }
    System.out.print("Enter the number of your choice: ");
    do {
      try {
        Integer choice = Integer.parseInt(System.console().readLine("\nPlease enter what type of item it is\n"));
        ItemType selectedType = itemTypes[choice - 1];
        return selectedType;
      } catch (Exception e) {
        System.out.println("Invalid input: " + e.getMessage());
      }
    } while (true);
  }

  public Double costPerDay() {
    Double costPerDay = null;
    do {
      try {
        Double choice = Double.parseDouble(System.console().readLine("\nEnter the desired cost per day: \n"));
        if (choice < 0) {
          System.out.println("Invalid input: please enter value above 0");
        } else {
          return choice;
        }
      } catch (Exception e) {
        System.out.println("Invalid input: " + e.getMessage());
      }
    } while (true);    
  }

  public ShortDescription shortDescription() {
    do {
      try {
        String choice = System.console().readLine("\nDescribe your item in short terms.\n");
        ShortDescription shortDesc = new ShortDescription(choice);
        return shortDesc;
      } catch (Exception e) {
        System.out.println("Invalid input: " + e.getMessage());
      }
    } while (true);
  }



  public ItemName itemName() {
    String name = null;
    ItemName itemname = null;
    do {
      try {
        name = System.console().readLine("\nPlease enter the items name:\n");
        itemname = new ItemName(name);
      } catch (Exception e) {
        System.out.println("Invalid input: " + e.getMessage());
      }
    } while (name == null);
    return itemname;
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
    System.out.println("7. Add Item");
    System.out.println("8. Start a new lending contract");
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
        case 7:
          return MenuOptions.AddItem;
        case 8:
          return MenuOptions.StartContract;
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
   * Selects an item.
   */
  public Item selectItem(Iterable<Item> items) {
    System.out.println("\nPlease select the id to select an item");
    int i = 1;
    int input = 0;
    for (Item item : items) {
      listItems(i, item);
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

    Iterator<Item> iterator = items.iterator();
    input = input - 1;
    int index = 0;
    Item itemToUse = null;

    while (input < i) {
      itemToUse = iterator.next();
      if (index == input) {
        break;
      }
      index++;
    }
    return itemToUse;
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
