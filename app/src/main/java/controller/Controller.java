package controller;

import model.Club;
import model.Member;
import model.modeltypes.Email;
import model.modeltypes.Name;
import model.modeltypes.PhoneNumber;
import view.ChangeableAspects;
import view.ConsoleUi;
import view.MenuOptions;

 
/**
 * The main controller class.
 */
public class Controller {
  ConsoleUi ui;
  Club club;

  Controller(ConsoleUi ui, Club club) {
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
          listAllMembers();
          break;
        case AddItem:
          //addItemForMember();
          break;
        default:
          System.out.println("Your entered option was not valid."); // This shouldn't print here. case Invalid?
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
  /* 
  private void addItemForMember() {
    ui.scannerOffset();
    Integer index = selectMember();
    String name = ui.nameInput();
    ItemType chosenType = ItemType.Other;
    Integer price = 0;
    while (true) {
      try {
        price = Integer.parseInt(ui.inputPrice());
        break;
      } catch (NumberFormatException e) {
        ui.enterInteger();
      }
    }
    while (true) {
      try {
        price = Integer.parseInt(ui.inputPrice());
        break;
      } catch (NumberFormatException e) {
        ui.enterInteger();
      }
    }
    
    try {

      ItemType[] allItemTypes = ItemType.values();

      while (true) {
        Integer option = Integer.parseInt(ui.whatType(allItemTypes));
        if (option > 0 && option < allItemTypes.length) {
          chosenType = allItemTypes[option];
          break;
        }
      }  
    } catch (NumberFormatException e) {
      ui.enterInteger();
    }
  
  
 
    String shortDesc = ui.shortDesc();


    System.out.println(index);
    System.out.println(name);
    System.out.println(price);
    System.out.println(chosenType);
    System.out.println(shortDesc);

    club.addItemIndex(index, name, price, chosenType, shortDesc);
  }
*/
  private void deleteMember() {
    Iterable<Member> members = club.getMembers();
    Member toDelete = ui.selectMember(members);
    club.delete(toDelete);
  }

  private void changeMember() {
    Iterable<Member> members = club.getMembers();
    Member toChange = ui.selectMember(members);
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
