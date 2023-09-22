package controller;

import java.io.Console;

import model.Club;
import model.Item;
import model.ItemType;
import model.Member;
import view.ConsoleUI;

 
class Controller {
  ConsoleUI ui;
  Club club;

  Controller(ConsoleUI ui, Club club) {
    this.ui = ui;
    this.club = club;
  }

  public void memberMenu() {
    try {


      club.addMember("John Doe", "john@doe", "0709123123");
      club.addMember("Kalle Anka", "KaLL3@anka", "0709123323");
      club.addMember("Jonte FLores", "jonathan@flores", "hej123123");
      

      while (true) {
        Integer choice = ui.showMemberMenu();
        switch (choice) {
          case 1:
            addMember();
            break;
          case 2:
            deleteMember();
            break;
          case 3:
          // viewMemberInfo();
            break;
          case 4:
            listAllMembers();
            break;
          case 5:
            //listMembers(true);
            break;
          case 6:
            addItemForMember();
            break;
          default:
            System.out.println("Invalid choice. Please enter a valid option.");
        }

      }
      
      
    } catch (Exception e) {
      System.out.println(e.getMessage());
    }
  }

  private void addMember() {
    String name = ui.nameInput();
    String email;
    String phone;


    while (true) {
      phone = ui.numberInput();
      if (club.isUniquePhone(phone)) {
        break;
      } 
      // return what the problem exactly is
    }

    while (true) {
      email = ui.emailInput();
      if (club.isUniqueEmail(email)) {
        break;
      } 
      // return what the problem exactly is
    }
    club.addMember(name, email, phone);
  }

  private void listAllMembers() {
    for (Member member : club.getMembers()) {
      ui.listMembersByName(member);
    }
  }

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
    while (true){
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

  private void deleteMember() {
    ui.scannerOffset();
    club.deleteIndex(selectMember());
  }

  private void changeMember() {
    ui.scannerOffset();
    Integer index = selectMember();
    try {
      Integer operation = Integer.parseInt(ui.changeMemberAspect());
      switch (operation) {
        case 1:
          break;
        case 2:
          break;
        case 3:
          break;
        default:
          ui.enterValidNumber();
        }
    } catch (NumberFormatException e) {
      ui.enterInteger();
    }
  }

  private Integer selectMember() {
    Integer index = -1;
    int i = 1;
    for (Member member : club.getMembers()) {
      ui.listMembers(i, member);
      i++;
    }

    while (true) {
      try {
        index = Integer.parseInt(ui.selectMember()) - 1;
        if (index >= 0 && index < club.getMemberAmount()) {
          break;
        }
      } catch (NumberFormatException e) {
        ui.enterInteger();
      }
    }    
    return index;
  }
}
