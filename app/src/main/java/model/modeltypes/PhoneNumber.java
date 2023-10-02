package model.modeltypes;

/**
 * Phone number class.
 */
public class PhoneNumber {
  private String phoneNumber;

  public PhoneNumber(String phoneNumber) {
    validatePhoneNumber(phoneNumber);
  }

  private void validatePhoneNumber(String phoneNumber) {
    if (phoneNumber.length() < 5) {
      throw new IllegalArgumentException("Phone number must be at least 5 characters long.");
    }
    this.phoneNumber = phoneNumber;
  }


  public String getPhoneNumberAsString() {
    return phoneNumber;
  }
}
