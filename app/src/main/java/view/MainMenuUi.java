package view;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import model.Contract;
import model.Item;
import model.Member;
import model.enums.ChangeableAspects;
import model.enums.ChangeableItemTypes;
import model.enums.ItemType;
import model.enums.MenuOptions;
import model.interfaces.Selectable;
import model.interfaces.SimpleInput;
import model.modeltypes.Email;
import model.modeltypes.ItemName;
import model.modeltypes.Name;
import model.modeltypes.PhoneNumber;
import model.modeltypes.ShortDescription;

/**
 * The console.
 */
public class MainMenuUi {
  BufferedReader reader = new BufferedReader(new InputStreamReader(System.in, StandardCharsets.UTF_8));
  
  interface SimpleConstructor<T> {
    T construct(String str);
  }

  /**
   * .
   */
  public void listMembersByName(Member member) {
    System.out.println(member.getName().getFirstAndLastName()
        + ", " + member.getEmail().getEmailAsString() + ", Items registred: " + member.getAmountOfItems() 
        + ", Credits: " + Double.toString(member.getCredits()));
  }

  public void listMembers(Integer i, Member member) {
    System.out.println(i + ". " + member.getName().getFirstAndLastName());
  }

  public void listItems(Integer i, Item item) {
    System.out.println(i + ". " + item.getName().getItemNameAsString());
  }

  public void listMembersByEmail(Member member) {
    System.out.println(member.getEmail() + " " + member.getName());
  }

  public void listMemberItem(Integer i, Selectable memberItemParent) {
    System.out.println(i + ". " + memberItemParent.getObjectName());
  }

  public void noMembersPrint() {
    System.out.println("No members available.");
  }

  /**
   * .
   */
  public ItemType itemType() {

    ItemType[] itemTypes = ItemType.values();
    for (int i = 0; i < itemTypes.length; i++) {
      System.out.println((i + 1) + ". " + itemTypes[i]);
    }
    System.out.print("Enter the number of your choice: ");
    do {
      try {
        System.out.println("\nPlease enter what type of item it is\n");
        Integer choice = Integer.parseInt(reader.readLine());
        ItemType selectedType = itemTypes[choice - 1];
        return selectedType;
      } catch (Exception e) {
        System.out.println("Invalid input: " + e.getMessage());
      }
    } while (true);
  }

  /**
   * .
   */
  public Double costPerDay() {
    do {
      try {
        System.out.println("\nEnter the desired cost per day: ");
        Double choice = Double.parseDouble(reader.readLine());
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

  /**
   * .
   */
  public ShortDescription shortDescription() {
    do {
      try {
        System.out.println("\nDescribe your item in short terms.");
        String choice = reader.readLine();
        if (choice != null) {
          ShortDescription shortDesc = new ShortDescription(choice);
          return shortDesc;
        }
      } catch (Exception e) {
        System.out.println("Invalid input: " + e.getMessage());
      }
    } while (true);
  }

  /**
   * .
   */
  public ItemName itemName() {
    String name = null;
    ItemName itemname = null;
    do {
      try {
        System.out.println("\nPlease enter the items name:");
        name = reader.readLine();
        if (name != null) {
          itemname = new ItemName(name);
        }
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
    System.out.println("Options:");
    System.out.println("1. Add Member");
    System.out.println("2. Delete Member");
    System.out.println("3. View Member Info");
    System.out.println("4. List Members (Simple)");
    System.out.println("5. List Members (Verbose)");
    System.out.println("6. Change Member");
    System.out.println("7. Add Item");
    System.out.println("8. Start a new lending contract");
    System.out.println("9. Delete Item");
    System.out.println("10. Change item");
    System.out.println("11. Advance day");
    System.out.println("12. View Item Info");
    System.out.println("13. Exit");

    try {
      System.out.println("Enter your choice:");
      int choice = Integer.parseInt(reader.readLine());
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
          return MenuOptions.ListMembersVerbose;
        case 6:
          return MenuOptions.ChangeMember;
        case 7:
          return MenuOptions.AddItem;
        case 8:
          return MenuOptions.StartContract;
        case 9:
          return MenuOptions.DeleteItem;
        case 10:
          return MenuOptions.ChangeItem;
        case 11:
          return MenuOptions.AdvanceDay;
        case 12:
          return MenuOptions.ViewItemInfo;
        case 13:
          return MenuOptions.Exit;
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

    try {
      System.out.println("Please enter your option:");
      int choice = Integer.parseInt(reader.readLine());
      switch (choice) {
        case 1:
          return ChangeableAspects.Name;
        case 2:
          return ChangeableAspects.PhoneNumber;
        case 3:
          return ChangeableAspects.Email;
        default:
          System.out.println("Invalid choice. Please enter a valid option.");
          return ChangeableAspects.Invalid;
      }
    } catch (Exception e) {
      System.out.println(e.getMessage());
    }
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
        System.out.println("\nPlease enter your first name:");
        firstName = reader.readLine();
        System.out.println("\nPlease enter your last name:");
        lastName = reader.readLine();
        if (firstName != null && lastName != null) {
          name = new Name(firstName, lastName);
        }
      } catch (Exception e) {
        System.out.println("Invalid input: " + e.getMessage());
      }
    } while (name == null);

    return name;
  }

  /**
   * Gets phone number input.
   */
  private <T extends SimpleInput> T selectSimple(SimpleConstructor<T> constructor, String prompt) {
    String str;
    T objectToUse = null;
    do {
      try {
        System.out.println(prompt);
        str = reader.readLine();
        objectToUse = constructor.construct(str);
      } catch (Exception e) {
        System.out.println("Invalid input: " + e.getMessage());
      }
    } while (objectToUse == null);
    return objectToUse;
  }

  public PhoneNumber phoneNumberInput() {
    return selectSimple(str -> new PhoneNumber(str), "Enter your phone number:");
  }

  public Email emailInput() {
    return selectSimple(str -> new Email(str), "Enter your email:");
  }

  /**
   * .
   */
  private <T extends Selectable> T selectType(Iterable<T> items, String prompt) {
    System.out.println(prompt);
    int i = 1;
    int input = 0;
    for (Selectable item : items) {
      listMemberItem(i, item);
      i++;
    }

    do {
      try {
        input = Integer.parseInt(reader.readLine());
      } catch (Exception e) {
        System.out.println("Invalid input, please enter an integer.");
      }
      if (input < 1 || input > i - 1) {
        System.out.println("Please input an option within the range");
      }
    } while (input < 1 || input > i - 1);

    Iterator<T> iterator = items.iterator();
    input = input - 1;
    int index = 0;
    T itemToUse = null;

    while (input < i) {
      itemToUse = iterator.next();
      if (input == index) {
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
    return selectType(members, "Enter the members number to choose:");
  }

  public Item selectItem(Iterable<Item> items) {
    return selectType(items, "Enter the items number to choose:");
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

  public void noItemsPrint() {
    System.out.println("No items available.");
  }

  /**
   * .
   */
  public ChangeableItemTypes changeItemAspect() {

    System.out.println("\nOptions:");
    System.out.println("1. Change name");
    System.out.println("2. Change Cost");
    System.out.println("3. Change Item type");
    System.out.println("4. Short description");

    try {
      System.out.println("Enter your choice:");
      int choice = Integer.parseInt(reader.readLine());
      switch (choice) {
        case 1:
          return ChangeableItemTypes.Name;
        case 2:
          return ChangeableItemTypes.CostPerDay;
        case 3:
          return ChangeableItemTypes.ItemType;
        case 4:
          return ChangeableItemTypes.ShortDescription;
        default:
          System.out.println("Invalid choice. Please enter a valid option.");
          return ChangeableItemTypes.Invalid;
      }
    } catch (Exception e) {
      System.out.println(e.getMessage());
    }
    return ChangeableItemTypes.Invalid;
  }

  public void modifyDescriptionPrint() {
    System.out.println("\n-- Successfully modified description! --");
  }

  public void modifyCostPrint() {
    System.out.println("\n-- Successfully modified cost! --");
  }

  public void modifyItemNamePrint() {
    System.out.println("\n-- Successfully modified item name! --");
  }

  public void modifyTypePrint() {
    System.out.println("\n --Successfully modified item type! --");
  }

  /**
   * .
   */
  public void listMembersVerbose(Member member) {
    System.out.println(member.getName().getFirstAndLastName()
        + ", " + member.getEmail().getEmailAsString());
    printItemsForMember(member);
  }

  /**
   * Fix so that it differs in print if member has item loaned currently or scheduled
   * (right now it dosent print scheduled ones. Only prints when active).
   */
  public void viewMemberInfo(Member member, int day) {
    System.out.println(member.getId() + ", " + member.getName().getFirstAndLastName()
        + ", " + member.getEmail().getEmailAsString() + ", " + member.getPhoneNumber().getPhoneNumberAsString()
        + ", " + member.getCreationDate() + ", " + member.getCredits());
    printItemsForMember(member);
    for (Contract contract : member.getContracts()) {
      if (contract.getBorrower() == member && contract.getStartDate() >= day && !contract.cancelledState()) {
        System.out.println("\n  -" + contract.getItem().getName().getItemNameAsString() + " is loaned from "
            + contract.getLender().getName().getFirstAndLastName() + " between day " + contract.getStartDate()
            + " and " + contract.getEndDate());
      }
    }
  }

  /**
   * .
   */
  public void printItemsForMember(Member member) {
    for (Item item : member.getItem()) {
      if (item.loanOutStatus() == true) {
        System.out.print("  -" + item.getName().getItemNameAsString() + ", Cost:" + item.getCost() + ", Type:"
             + item.getType() + ", Status: Loaned out to " +  item.loanedTo().getName().getFirstAndLastName());
        for (Contract contract : member.getContracts()) {
          if (item.getName() == contract.getItem().getName()) {
            System.out.println(" for time period: " + contract.getStartDate() + " - " + contract.getEndDate());
          }
        }

      } else {
        System.out.println("  -" + item.getName().getItemNameAsString() + ", Cost:" + item.getCost() + ", Type:"
             + item.getType() + ", Status: Available for lending.");
      }
    }
  }

  /**
   * .
   */
  public void viewItemInfo(Item item) {
    System.out.print("  -" + item.getName().getItemNameAsString() + ", Cost:" + item.getCost() + ", Type:"
        + item.getType() + ", Short descritpion: " + item.getShortDesc() + ", Owner: "
        + item.getOwner().getName().getFirstAndLastName() + ", Creation date: " + item.getCreationDate() + "\n");

    for (Contract contract : item.getContracts()) {
      if (contract.getItem() == item) {
        viewContractInfo(contract);
      }
    }
  }

  /**
   * .
   */
  public void viewContractInfo(Contract contract) {
    System.out.println("Contract for " + contract.getItem().getName().getItemNameAsString() + ". Loaned from "
        + contract.getLender().getName().getFirstAndLastName() + " to "
        + contract.getBorrower().getName().getFirstAndLastName() + " between day " + contract.getStartDate() + " and "
        + contract.getEndDate() + " for a cost of " + contract.getCostPerDay() + " per day.");
  }

  public void noItemsYouAffordPrint() {
    System.out.println("No items you can afford.");
  }

  public void alreadyBorrowingPrint() {
    System.out.println("You are already borrowing an item.");
  }

  public Integer startTimeInput() {
    return (timeInput("In how many days do you want to borrow the item?"));
  }

  public Integer endTimeInput() {
    return (timeInput("In how many days do you want to return the item?"));
  }

  private Integer timeInput(String prompt) {
    Integer days = null;
    do {
      try {
        System.out.println("\n" + prompt + "\n");
        days = Integer.parseInt(reader.readLine());
      } catch (Exception e) {
        System.out.println("Invalid input: Please enter a whole number");
      }
    } while (days == null);
    return days;
  }

  public void startTimeAfterEndTimePrint() {
    System.out.println("Start time must be before end time.");
  }

  public void itemBusyPrint(Integer element) {
    System.out.println(element + " is already booked.");
  }

  public void notEnoughCreditsPrint() {
    System.out.println("You cannot affor this item.");
  }

  public void printCurrentDay(Integer time) {
    System.out.println("\nCurrent day: " + time);
  }

  /**
   * Prints the contract state.
   */
  public void printContractState(Contract contract) {
    if (contract.isActive()) {
      System.out.println(contract.getItem().getObjectName() + "has been loaned out");
    } else {
      System.out.println(contract.getItem().getObjectName() + "has been returned");
    }
  }
}
