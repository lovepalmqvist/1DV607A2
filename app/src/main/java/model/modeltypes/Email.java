package model.modeltypes;

import model.interfaces.SimpleInput;

/**
 * Email class.
 */
public class Email implements SimpleInput {
  private String email;

  public Email(String email) {
    validateEmail(email);
  }

  private void validateEmail(String email) {
    if (!email.contains("@")) {
      throw new IllegalArgumentException("Email must contain @");
    }
    if (!email.contains(".")) {
      throw new IllegalArgumentException("Email must contain .");
    }
    if (email.length() < 5) {
      throw new IllegalArgumentException("Email must be at least 5 characters long.");
    }
    this.email = email.toLowerCase();
  }

  public String getEmailAsString() {
    return email;
  }
}
