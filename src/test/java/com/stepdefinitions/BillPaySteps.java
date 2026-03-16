package com.stepdefinitions;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;

import com.base.BaseTest;
import com.pages.BillPayPage;
import com.prowidesoftware.swift.model.mt.mt1xx.MT103;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import net.bytebuddy.asm.Advice.Local;

// selenium actions logic
public class BillPaySteps extends BaseTest {

    //Use Threadlocal driver from BaseTest
    BillPayPage billPayPage = new BillPayPage(getDriver());
        private String capturedAmount;
        private String capturedAccount;
        private String mt103Message;
        private String isoMessage;
                
@Given("User navigates to the {string} section")
            public void user_navigates_to_the_section(String string) {
                //here i want to click on BillPay button
            
                billPayPage.clickBillPay();
            
                
    }
@Then("User enters payee details")
        public void user_enters_payee_details(DataTable table) {
            Map<String, String> data = table.asMap(String.class , String.class);
            billPayPage.fillForm(
            data.get("Payee Name"),
            data.get("Address"), 
            data.get("City"),
            data.get ("State"), 
            data.get("Zip Code"), 
            data.get("Phone"),
            data.get("Accounts"),
            data.get("Verify Account"), 
            data.get("Amount"));   
            
            this.capturedAmount = data.get("Amount");
            this.capturedAccount = data.get("Accounts");
}
@Then("User clicks on {string}")
public void user_clicks_on(String string) {
    billPayPage.sendPayment();
}
@Then("the payment should be successful with message {string}")
public void the_payment_should_be_successful_with_message(String expectedMessage) {
    // wait.until(ExpectedConditions.presenceOfElementLocated(By.id("billpayForm")));
    // Assert.assertTrue(billPayPage.getConfirmationMessage().contains(expectedMessage));

    String actualMessage = billPayPage.getConfirmationMessage();

    System.out.println("DEBUG --> Expected Message " +expectedMessage);
    System.out.println("DEBUG -> actual Messsage "+actualMessage);

    Assert.assertEquals(expectedMessage, actualMessage);

}
@Then("the engine should convert the payment to {string} format")
public void the_engine_should_convert_the_payment_to_format(String format) {
    DateTimeFormatter swiftDateFormat = DateTimeFormatter.ofPattern("yyMMdd");
    String currentDate = LocalDate.now().format(swiftDateFormat);
    mt103Message = "{1:FO1BANKBEBBAZZZ}{4:\n" +":20:PAYMENT" + System.currentTimeMillis() +
    "\n" + ":32A:" + currentDate + "USD" + capturedAmount + ",\n" + "50K:/ " +capturedAccount + ",\n" +
    "59:/RECEIVER123\n" + "-}";

    System.out.println("---Generated MT103 Message ---\n" +mt103Message);
    Assert.assertTrue((mt103Message.contains(capturedAmount)));
    
}
@Then("the engine should transform the MT103 to {string} format")
public void the_engine_should_transform_the_mt103_to_format(String string) {
    DateTimeFormatter swiftDateFormat2 = DateTimeFormatter.ofPattern("yyMMdd");
    String currentDate = LocalDateTime.now().format(swiftDateFormat2);
isoMessage = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n" +
        "<Document xmlns=\"urn:iso:std:iso:20022:tech:xsd:pacs.008.001.02\">\n" +
        "  <CstmrCdtTrf>\n" +
        "    <GrpHdr>\n" +
        "      <MsgId>APEX-" + System.currentTimeMillis() + "</MsgId>\n" +
        "      <CreDtTm>" + currentDate + "T10:30:00Z</CreDtTm>\n" +
        "      <NbOfTxs>1</NbOfTxs>\n" +
        "    </GrpHdr>\n" +
        "    <CdtTrfTxInf>\n" +
        "      <PmtId><EndToEndId>BILL-PAY-001</EndToEndId></PmtId>\n" +
        "      <IntrBkSttlmAmt Ccy=\"USD\">" + capturedAmount + "</IntrBkSttlmAmt>\n" +
        "      <DbtrAcct>\n" +
        "        <Id><Othr><Id>" + capturedAccount + "</Id></Othr></Id>\n" +
        "      </DbtrAcct>\n" +
        "    </CdtTrfTxInf>\n" +
        "  </CstmrCdtTrf>\n" +
        "</Document>";

    System.out.println("--- ISO 20022 (pacs.008) MESSAGE GENERATED ---");
    System.out.println(isoMessage);
}

@Then("the final ISO converted message should contain the amount {string}")
public void the_final_iso_converted_message_should_contain_the_amount(String amount) {
    Assert.assertTrue("ISO Message doesnot match amount", 
    isoMessage.contains(" <IntrBkSttlmAmt Ccy=\"USD\">" + amount + "</IntrBkSttlmAmt>"));
}


}
