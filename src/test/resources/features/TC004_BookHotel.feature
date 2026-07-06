Feature: OMR Branch Book Hotel Functionality
  This feature verifies hotel booking with Card and UPI payment,
  including GST, special request, payment validation, and booking confirmation.

  Background:
    Given User is on the OMR Branch hotel page
    When User enters "rmohammedthaha@gmail.com" and "@Thaha@123"
    Then User should verify success message after login "Welcome Mohamed"
    When User search hotel "Tamil Nadu", "Chennai", "Suite", "25-05-2026", "26-05-2026", "1-One", "2-Two" and "1"
    Then User should verify after search hotel success message "Select Hotel"
@book
  Scenario Outline: Verify book hotel with GST card payment and special request
    When User save the last hotel name and hotel price
    And User select the last hotel and accept the alert
    Then User should verify after select success message "Book Hotel"
    When User add Guest Details "<Select Salutation>", "<First Name>", "<Last Name>", "<Mobile No.>" and "<Email>"
    And User add GST Details "<Enter Registration No.>", "<Enter Company Name>" and "<Enter Company Address>"
    And User add Special Request "<Request>"
    And User enter payment details, proceed with Card Type "<Card Type>"
      | Select Card | Card No          | Card Name | Month | Year | CVV |
      | Visa        | 5555555555552223 | Your name | July  | 2025 | 123 |
      | MasterCard  | 5555555555554444 | Your name | July  | 2025 | 123 |
      | Amex        | 5555555555550000 | Your name | July  | 2025 | 123 |
      | Discover    | 5555555555556666 | Your name | July  | 2025 | 123 |
    And User should verify after hotel booking success message "Booking is Confirmed" and save the order ID
    Then User should verify same selected Hotel is booked or not

    Examples:
      | Select Salutation | First Name | Last Name | Mobile No. | Email          | Enter Registration No. | Enter Company Name | Enter Company Address | Request      | Card Type |
      | Mr.               | Mohamed    | Thaha     | 9043022127 | rmohammedthaha@gmail.com | 123456789012345        | TCS    | Chennai               | Need parking | Visa      |
@book
  Scenario Outline: Verify book hotel with GST card payment and without special request
    When User save the last hotel name and hotel price
    And User select the last hotel and accept the alert
    Then User should verify after select success message "Book Hotel"
    When User add Guest Details "<Select Salutation>", "<First Name>", "<Last Name>", "<Mobile No.>" and "<Email>"
    And User add GST Details "<Enter Registration No.>", "<Enter Company Name>" and "<Enter Company Address>"
    And User enter payment details, proceed with Card Type "<Card Type>"
      | Select Card | Card No          | Card Name | Month | Year | CVV |
      | Visa        | 5555555555552223 | Your name | July  | 2025 | 123 |
      | MasterCard  | 5555555555554444 | Your name | July  | 2025 | 123 |
      | Amex        | 5555555555550000 | Your name | July  | 2025 | 123 |
      | Discover    | 5555555555556666 | Your name | July  | 2025 | 123 |
    And User should verify after hotel booking success message "Booking is Confirmed" and save the order ID
    Then User should verify same selected Hotel is booked or not

    Examples:
      | Select Salutation | First Name | Last Name | Mobile No. | Email          | Enter Registration No. | Enter Company Name | Enter Company Address | Card Type |
      | Mr.               | Mohamed    | Thaha     | 9043022127| rmohammedthaha@gmail.com | 123456789012345        | TCS    | Chennai               | Visa      |
@book
  Scenario Outline: Verify book hotel without GST card payment and with special request
    When User save the last hotel name and hotel price
    And User select the last hotel and accept the alert
    Then User should verify after select success message "Book Hotel"
    When User add Guest Details "<Select Salutation>", "<First Name>", "<Last Name>", "<Mobile No.>" and "<Email>"
    And User add Special Request "<Request>"
    And User enter payment details, proceed with Card Type "<Card Type>"
      | Select Card | Card No          | Card Name | Month | Year | CVV |
      | Visa        | 5555555555552223 | Your name | July  | 2025 | 123 |
      | MasterCard  | 5555555555554444 | Your name | July  | 2025 | 123 |
      | Amex        | 5555555555550000 | Your name | July  | 2025 | 123 |
      | Discover    | 5555555555556666 | Your name | July  | 2025 | 123 |
    And User should verify after hotel booking success message "Booking is Confirmed" and save the order ID
    Then User should verify same selected Hotel is booked or not

    Examples:
      | Select Salutation | First Name | Last Name | Mobile No. | Email          | Request      | Card Type |
      | Mr.               | Mohamed    | Thaha      | 9043022127 | rmohammedthaha@gmail.com | Need parking | Visa      |
@book
  Scenario Outline: Verify book hotel without GST card payment and without special request
    When User save the last hotel name and hotel price
    And User select the last hotel and accept the alert
    Then User should verify after select success message "Book Hotel"
    When User add Guest Details "<Select Salutation>", "<First Name>", "<Last Name>", "<Mobile No.>" and "<Email>"
    And User enter payment details, proceed with Card Type "<Card Type>"
      | Select Card | Card No          | Card Name | Month | Year | CVV |
      | Visa        | 5555555555552223 | Your name | July  | 2025 | 123 |
      | MasterCard  | 5555555555554444 | Your name | July  | 2025 | 123 |
      | Amex        | 5555555555550000 | Your name | July  | 2025 | 123 |
      | Discover    | 5555555555556666 | Your name | July  | 2025 | 123 |
    And User should verify after hotel booking success message "Booking is Confirmed" and save the order ID
    Then User should verify same selected Hotel is booked or not

    Examples:
      | Select Salutation | First Name | Last Name | Mobile No. | Email          | Card Type |
      | Mr.               | Mohamed   | Thaha     | 9043022127 | rmohammedthaha@gmail.com | Visa      |
@book
  Scenario Outline: Verify card payment error messages without entering payment details
    When User save the last hotel name and hotel price
    And User select the last hotel and accept the alert
    Then User should verify after select success message "Book Hotel"
    When User add Guest Details "<Select Salutation>", "<First Name>", "<Last Name>", "<Mobile No.>" and "<Email>"
    And User add GST Details "<Enter Registration No.>", "<Enter Company Name>" and "<Enter Company Address>"
    And User add Special Request "<Request>"
    And User click credit card
    And User click submit without entering payment details
    Then User should verify after payment details error message "Please select your card type", "Please select your card", "Please provide your card number", "Please provide name on your card", "Please provide your Card Expiry Date" and "Please provide your Card's security code"

    Examples:
      | Select Salutation | First Name | Last Name | Mobile No. | Email          | Enter Registration No. | Enter Company Name | Enter Company Address | Request      |
      | Mr.               | Mohamed    | Thaha     | 9043022127 | rmohammedthaha@gmail.com | 123456789012345        | TCS        | Chennai               | Need parking |
@book
  Scenario Outline: Verify book hotel with GST UPI payment and special request
    When User save the last hotel name and hotel price
    And User select the last hotel and accept the alert
    Then User should verify after select success message "Book Hotel"
    When User add Guest Details "<Select Salutation>", "<First Name>", "<Last Name>", "<Mobile No.>" and "<Email>"
    And User add GST Details "<Enter Registration No.>", "<Enter Company Name>" and "<Enter Company Address>"
    And User add Special Request "<Request>"
    And User enter upi details "<UPI ID>" and click submit
    And User should verify after hotel booking success message "Booking is Confirmed" and save the order ID
    Then User should verify same selected Hotel is booked or not

    Examples:
      | Select Salutation | First Name | Last Name | Mobile No. | Email          | Enter Registration No. | Enter Company Name | Enter Company Address | Request      | UPI ID       |
      | Mr.               | Mohamed     | Thaha     | 9043022127 | rmohammedthaha@gmail.com | 123456789012345        | TCS       | Chennai               | Need parking | test@okicici |
@book
  Scenario Outline: Verify book hotel with GST UPI payment and without special request
    When User save the last hotel name and hotel price
    And User select the last hotel and accept the alert
    Then User should verify after select success message "Book Hotel"
    When User add Guest Details "<Select Salutation>", "<First Name>", "<Last Name>", "<Mobile No.>" and "<Email>"
    And User add GST Details "<Enter Registration No.>", "<Enter Company Name>" and "<Enter Company Address>"
    And User enter upi details "<UPI ID>" and click submit
    And User should verify after hotel booking success message "Booking is Confirmed" and save the order ID
    Then User should verify same selected Hotel is booked or not

    Examples:
      | Select Salutation | First Name | Last Name | Mobile No. | Email          | Enter Registration No. | Enter Company Name | Enter Company Address | UPI ID       |
      | Mr.               | Mohamed  | Thaha      | 9043022127 | rmohammedthaha@gmail.com | 123456789012345        | TCS      | Chennai               | test@okicici |
@book
  Scenario Outline: Verify book hotel without GST UPI payment and with special request
    When User save the last hotel name and hotel price
    And User select the last hotel and accept the alert
    Then User should verify after select success message "Book Hotel"
    When User add Guest Details "<Select Salutation>", "<First Name>", "<Last Name>", "<Mobile No.>" and "<Email>"
    And User add Special Request "<Request>"
    And User enter upi details "<UPI ID>" and click submit
    And User should verify after hotel booking success message "Booking is Confirmed" and save the order ID
    Then User should verify same selected Hotel is booked or not

    Examples:
      | Select Salutation | First Name | Last Name | Mobile No. | Email          | Request      | UPI ID       |
      | Mr.               | Mohamed     | Thaha    | 9043022127 | rmohammedthaha@gmail.com | Need parking | test@okicici |
@book
  Scenario Outline: Verify book hotel without GST UPI payment and without special request
    When User save the last hotel name and hotel price
    And User select the last hotel and accept the alert
    Then User should verify after select success message "Book Hotel"
    When User add Guest Details "<Select Salutation>", "<First Name>", "<Last Name>", "<Mobile No.>" and "<Email>"
    And User enter upi details "<UPI ID>" and click submit
    And User should verify after hotel booking success message "Booking is Confirmed" and save the order ID
    Then User should verify same selected Hotel is booked or not

    Examples:
      | Select Salutation | First Name | Last Name | Mobile No. | Email          | UPI ID       |
      | Mr.               | Mohamed     | Thaha      | 9043022127| rmohammedthaha@gmail.com | test@okicici |
@book
  Scenario Outline: Verify UPI payment error message without entering UPI ID
    When User save the last hotel name and hotel price
    And User select the last hotel and accept the alert
    Then User should verify after select success message "Book Hotel"
    When User add Guest Details "<Select Salutation>", "<First Name>", "<Last Name>", "<Mobile No.>" and "<Email>"
    And User add GST Details "<Enter Registration No.>", "<Enter Company Name>" and "<Enter Company Address>"
    And User add Special Request "<Request>"
    And User click upi
    And User click submit without entering payment details
    Then User should verify after payment details error message "Please provide your UPI ID"

    Examples:
      | Select Salutation | First Name | Last Name | Mobile No. | Email          | Enter Registration No. | Enter Company Name | Enter Company Address | Request      |
      | Mr.               | Mohamed     | Thaha     | 9043022127 | rmohammedthaha@gmail.com | 123456789012345        | TCS        | Chennai               | Need parking |
