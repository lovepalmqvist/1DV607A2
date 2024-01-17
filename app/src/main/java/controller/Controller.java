package controller;

import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.util.ArrayList;
import model.Club;
import model.Contract;
import model.Item;
import model.Member;
import model.enums.ChangeableAspects;
import model.enums.ChangeableItemTypes;
import model.enums.ItemType;
import model.enums.MenuOptions;
import model.interfaces.ContractStateListener;
import model.modeltypes.Email;
import model.modeltypes.ItemName;
import model.modeltypes.Name;
import model.modeltypes.PhoneNumber;
import model.modeltypes.ShortDescription;
import view.MainMenuUi;

 
/**
 * The main controller class.
 */
public class Controller implements ContractStateListener {
  MainMenuUi ui;
  Club club;

  @SuppressFBWarnings(value = "EI_EXPOSE_REP", justification = "We want this.")
  public Controller(MainMenuUi ui, Club club) {
    this.ui = ui;
    this.club = club;
  }

  public void onContractStateChanged(Contract contract) {
    // Logic to handle contract state change
    ui.printContractState(contract);
  }

  /**
   * Main menu.
   */
  public void memberMenu() {
    while (true) {
      ui.printCurrentDay(club.getTime());
      MenuOptions option = ui.showMemberMenu();
      switch (option) {
        case AddMember:
          addMember();
          break;
        case DeleteMember:
          deleteMember();
          break;
        case ChangeMember:
          changeMember();
          break;
        case ViewMemberInfo:
          viewMemberInfo();
          break;
        case ListMembersSimple:
          listAllMembers();
          break;
        case ListMembersVerbose:
          listAllMembersVerbose();
          break;
        case AddItem:
          addItemForMember();
          break;
        case StartContract:
          startContract();
          break;
        case DeleteItem:
          deleteItem();
          break;
        case ChangeItem:
          changeItem();
          break;
        case AdvanceDay:
          advanceDay();
          break;
        case ViewItemInfo:
          viewItemInfo();
          break;
        case Exit:
          return;
        default:
          break;
      }
    }
  }

  public void advanceDay() {
    club.advanceDay();
  }

  private void viewItemInfo() {
    ArrayList<Item> items = new ArrayList<>();
    for (Member member : club.getMembers()) {
      for (Item item : member.getItem()) {
        items.add(item);
      }
    }
    if (items.size() == 0) {
      ui.noItemsPrint();
      return;
    }
    Item toView = ui.selectItem(items);
    if (toView == null) {
      return;
    }
    ui.viewItemInfo(toView);
  }

  private void viewMemberInfo() {
    Iterable<Member> members = club.getMembers();
    if (club.getMemberAmount() == 0) {
      ui.noMembersPrint();
      return;
    }
    Member toView = ui.selectMember(members);
    if (toView == null) {
      return;
    }
    ui.viewMemberInfo(toView, club.getTime());
  }

  /**
   * Adds a member to the club.
   */
  public void addMember() {
    Name name = ui.nameInput();
    Email email = null; 
    PhoneNumber phone = null;

    while (true) {
      email = ui.emailInput();
      if (club.isUniqueEmail(email) && email != null) {
        break;
      } else {
        ui.emailNotUnique();
      }
    }

    while (true) {
      phone = ui.phoneNumberInput();
      if (club.isUniquePhone(phone) && phone != null) {
        break;
      } else {
        ui.phoneNotUnique();
      }
    }

    club.addMember(name, email, phone);
    ui.memberAddedPrint();
  }

  private void listAllMembers() {
    for (Member member : club.getMembers()) {
      ui.listMembersByName(member);
    }
  }
  
  private void addItemForMember() {
    if (club.getMemberAmount() == 0) {
      ui.noMembersPrint();
      return;
    }
    Member toAddFor = ui.selectMember(club.getMembers());
    if (toAddFor == null) {
      return;
    }
    ItemName name = ui.itemName();
    ItemType type = ui.itemType();
    Double costPerDay = ui.costPerDay();
    ShortDescription shortDesc = ui.shortDescription();
    
    toAddFor.createItem(name, costPerDay, type, shortDesc, toAddFor, club.getTime());
  }

  private void listAllMembersVerbose() {
    for (Member member : club.getMembers()) {
      ui.listMembersVerbose(member);
    }
  }

  private void startContract() {
    Iterable<Member> members = club.getMembers();
    Member selectedBorrower = ui.selectMember(members);
    ArrayList<Item> affordableItems = club.getAffordableItems(selectedBorrower);


    if (club.getAllLoanableItems(selectedBorrower).size() == 0) {
      ui.noItemsPrint();
      return;
    }

    if (selectedBorrower.isBorrowing()) {
      ui.alreadyBorrowingPrint();
      return;
    }

    if (affordableItems.size() == 0) {
      ui.noItemsYouAffordPrint();
      return;
    }
    
    Item selectItem = ui.selectItem(affordableItems);

    Integer startTime = ui.startTimeInput() + club.getTime();
    Integer endTime = ui.endTimeInput() + club.getTime();

    if ((endTime - startTime) * selectItem.getCost() > selectedBorrower.getCredits()) {
      ui.notEnoughCreditsPrint();
      return;
    }

    if (startTime >= endTime) {
      ui.startTimeAfterEndTimePrint();
      return;
    }

    for (Integer element : club.datesToBook(startTime, endTime)) {
      if (selectItem.busyDays().contains(element)) {
        ui.itemBusyPrint(element);
        return;
      }
    }
    Contract contract = club.startContract(selectItem.getOwner(), selectedBorrower, selectItem, startTime, endTime,
        this);
    contract.setStateListener(this);
  }

  private void deleteMember() {
    Iterable<Member> members = club.getMembers();
    if (club.getMemberAmount() == 0) {
      ui.noMembersPrint();
      return;
    }
    Member toDelete = ui.selectMember(members);
    club.delete(toDelete);
  }

  private void deleteItem() {
    Member member = ui.selectMember(club.getMembers());
    if (member.getAmountOfItems() == 0) {
      ui.noItemsPrint();
      return;
    }
    Iterable<Item> items = member.getItem();
    Item toDelete = ui.selectItem(items);
    member.deleteItem(toDelete);
    
  }

  private void changeMember() {
    Iterable<Member> members = club.getMembers();
    if (club.getMemberAmount() == 0) {
      ui.noMembersPrint();
      return;
    }
    Member toChange = ui.selectMember(members);
    if (toChange == null) {
      return;
    }
    ChangeableAspects aspect = ui.changeMemberAspect();
    if (aspect == ChangeableAspects.Name) {
      Name newName = ui.nameInput();
      toChange.modifyName(newName);
      ui.memberChangedNamePrint();
    } else if (aspect == ChangeableAspects.Email) {
      Email newEmail = null;
      while (true) {
        newEmail = ui.emailInput();
        if (club.isUniqueEmail(newEmail) && newEmail != null) {
          break;
        } else {
          ui.emailNotUnique();
        }
      }
      toChange.modifyEmail(newEmail);
      ui.memberChangedEmailPrint();

    } else if (aspect == ChangeableAspects.PhoneNumber) { 
      PhoneNumber phone = null;
      while (true) {
        phone = ui.phoneNumberInput();
        if (club.isUniquePhone(phone) && phone != null) {
          break;
        } else {
          ui.phoneNotUnique();
        }
      }
      toChange.modifyPhoneNumber(phone);
      ui.memberChangedPhonePrint();
    } 
  }

  private void changeItem() {
    Iterable<Member> members = club.getMembers();
    if (club.getMemberAmount() == 0) {
      ui.noMembersPrint();
      return;
    }
    Member toChange = ui.selectMember(members);
    if (toChange == null) {
      return;
    }

    Iterable<Item> items = toChange.getItem();
    if (toChange.getAmountOfItems() == 0) {
      ui.noItemsPrint();
      return;
    }
    Item item = ui.selectItem(items);
    if (item == null) {
      return;
    }

    ChangeableItemTypes aspect = ui.changeItemAspect();
    if (aspect == ChangeableItemTypes.Name) {
      ItemName newName = ui.itemName();
      item.modifyItemName(newName);
      ui.modifyItemNamePrint();
    } else if (aspect == ChangeableItemTypes.CostPerDay) {
      Double newEmail = null;
      newEmail = ui.costPerDay();
      item.modifyCost(newEmail);
      ui.modifyCostPrint();

    } else if (aspect == ChangeableItemTypes.ItemType) { 
      ItemType type = ui.itemType();
      
      item.modifyType(type);
      ui.modifyTypePrint();
    } else if (aspect == ChangeableItemTypes.ShortDescription) { 
      ShortDescription desc = ui.shortDescription();
      item.modifyDescription(desc);
      ui.modifyDescriptionPrint();
    } 
  }
}
