package controller;

import model.Club;
import model.Item;
import model.Member;
import model.enums.ChangeableAspects;
import model.enums.ItemType;
import model.enums.MenuOptions;
import model.modeltypes.Email;
import model.modeltypes.ItemName;
import model.modeltypes.Name;
import model.modeltypes.PhoneNumber;
import model.modeltypes.ShortDescription;
import view.MainMenuUi;
 
/**
 * The main controller class.
 */
public class Controller {
  MainMenuUi ui;
  Club club;

  Controller(MainMenuUi ui, Club club) {
    this.ui = ui;
    this.club = club;
  }

  /**
   * Main menu.
   */
  public void memberMenu() {
    while (true) {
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
          //viewMemberInfo();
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
        default:
          System.out.println("Your entered option was not valid."); 
          break;
      }
    }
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
    
    Item item = new Item(name, costPerDay, type, shortDesc, toAddFor);
    toAddFor.addItem(item);
  }

  private void listAllMembersVerbose() {
    for (Member member : club.getMembers()) {
      ui.listMembersVerbose(member);
    }
  }

  



  private void startContract() {
    Iterable<Member> members = club.getMembers();
    Member selectedLender = ui.selectMember(members);
    Member selectedBorrower = ui.selectMember(members);
    Iterable<Item> items = selectedLender.getItem();
    Item itemToUse = ui.selectItem(items);
    club.startContract(selectedLender, selectedBorrower, itemToUse);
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

}
