package model.modeltypes;


/**
 * Name class that holds the first and last name of a member.
 */
public class Name {
  String firstName;
  String lastName;
  String firstAndLastName;

  public Name(String firstName, String lastName) {
    validateName(firstName, lastName);
  }

  private void validateName(String firstName, String lastName) {
    if (firstName.length() < 2) {
      throw new IllegalArgumentException("First name must be at least 2 characters long.");
    }
    if (lastName.length() < 2) {
      throw new IllegalArgumentException("Last name must be at least 2 characters long.");
    }
    if (!firstName.matches(("[a-zA-Z]+"))) {
      throw new IllegalArgumentException("First name may only contain letters.");
    }
    if (!lastName.matches(("[a-zA-Z]+"))) {
      throw new IllegalArgumentException("Last name may only contain letters.");
    }
    this.firstName = firstName;
    this.lastName = lastName;
    this.firstAndLastName = firstName + " " + lastName;
  }

  public String getFirstName() {
    return firstName;
  }

  public String getLastName() {
    return lastName;
  }

  public String getFirstAndLastName() {
    return firstAndLastName;
  }
}
