Feature: ParaBank Bill Payment and Message Conversion 
  As a bank User
  I want to pay a Bill
  So that the system generates the corresponding MT103 and ISO 20022 messages

Background:
   Given the user navigates to the ParaBank login page
    When the user enters "shruti_11" and password "shruti11"
    And click on login buttone
@BillPay
Scenario Outline: User navigates to the BillPay and makes a payment
    Given User navigates to the "Bill Pay" section
    Then User enters payee details
            |Payee Name    |  <payeeName>   |
            |Address       | 123 Bank street|
            |City          | Mumbai         |
            |State         | Maharashtra    |
            |Zip Code      | 400011         |
            |Phone         | 9876543210     |
            |Accounts      | <accountNum>   |
            |Verify Account| <accountNum>   |
            |Amount        | <amount>       |
    And User clicks on "Send Payment"
    Then the payment should be successful with message "Bill Payment Complete"
    And the engine should convert the payment to "MT103" format
    And the engine should transform the MT103 to "ISO 20022" format
    And the final ISO converted message should contain the amount "<amount>"

    Examples:
        |payeeName | accountNum  | amount |
        |relaince  | 20004       | 100   |
        # |Airtel    | 98761       | 500    |
        # |Tata      | 12345       | 2500   |



