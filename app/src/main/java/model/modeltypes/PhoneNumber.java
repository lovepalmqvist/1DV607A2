package model.modeltypes;

import model.interfaces.SimpleInput;

/**
 * Phone number class.
 */
public class PhoneNumber implements SimpleInput {
  private String phoneNumber;

  public PhoneNumber(String phoneNumber) {
    validatePhoneNumber(phoneNumber);
  }

  private void validatePhoneNumber(String phoneNumber) {
    if (phoneNumber.length() < 5) {
      throw new IllegalArgumentException("Phone number must be at least 5 characters long.");
    }
    if (!phoneNumber.matches(("^[+0-9]+$"))) {
      throw new IllegalArgumentException("Phone number may only contain numbers.");
    }
    this.phoneNumber = phoneNumber;
  }


  public String getPhoneNumberAsString() {
    return phoneNumber;
  }
}
