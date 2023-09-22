package view;

import java.util.Scanner;

import model.ItemType;
import model.Member;

/**
 * .
 */
public class ConsoleUI {
  Scanner scanner = new Scanner(System.in);

  public void listMembersByName(Member member) {
    System.out.println(member.getName() + " " + member.getEmail());
  }

    public void listMembers( Integer i, Member member) {
    System.out.println(i +". " +member.getName() + " " + member.getEmail());
  }

  public void listMembersByEmail(Member member) {
    System.out.println(member.getEmail() + " " + member.getName());
  }

  public Integer showMemberMenu(){
    System.out.println("\nOptions:");
    System.out.println("1. Add Member");
    System.out.println("2. Delete Member");
    System.out.println("3. View Member Info");
    System.out.println("4. List Members (Simple)");
    System.out.println("5. List Members (Verbose)");
    System.out.println("6. Exit");
    System.out.print("Enter your choice: ");
    int choice = scanner.nextInt();
    return choice;
  }

  public String changeMemberAspect(){
    System.out.println("\nOptions:");
    System.out.println("1. Change name");
    System.out.println("2. Change phone number");
    System.out.println("3. Change email");
    System.out.print("Enter your choice: ");
    String choice = scanner.nextLine();
    return choice;
  }

  public String nameInput() {
    System.out.println("Please enter your name");
    scanner.nextLine(); // Consume newline character
    String choice = scanner.nextLine();
    return choice;
  }

  public String numberInput() {
    System.out.println("Please enter your phone number");
    scanner.nextLine(); // Consume newline character
    String choice = scanner.nextLine();
    return choice;
    
  }

  public String emailInput() {
    System.out.println("Please enter your email");
    String choice = scanner.nextLine();
    return choice;
  }

  public String selectMember() {
    System.out.println("Please select the id to select an member");
    String choice = scanner.nextLine();
    return choice;
  }

  public void enterInteger(){
    System.out.println("Please enter an integer");
  }

  public void scannerOffset() {
    scanner.nextLine(); // Consume newline character
  }

  public void enterValidNumber(){
    System.out.println("Please enter an integer within the bounds");
  }

  public String inputPrice(){
    System.out.println("Please enter your desired price as a whole number");
    String choice = scanner.nextLine();
    return choice;
  }

  public String shortDesc(){
    System.out.println("Please enter your desired description");
    String choice = scanner.nextLine();
    return choice;
  }

  public String whatType(ItemType[] allItemTypes) {
    System.out.println("\nOptions:");
    int i = 1;

    for (ItemType itemType : allItemTypes) {
      System.out.println(i+". " + itemType);
      i++;
    }
    System.out.print("Enter your choice: ");
    String choice = scanner.nextLine();
    return choice;
  }
}
