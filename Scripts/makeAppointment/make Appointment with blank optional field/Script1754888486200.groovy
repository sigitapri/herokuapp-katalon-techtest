import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

WebUI.openBrowser('')

//@Given User already on Home Page
WebUI.navigateToUrl('https://katalon-demo-cura.herokuapp.com/')

//@And User click side bar menu
WebUI.click(findTestObject('Object Repository/Login/Page_CURA Healthcare Service/i_CURA Healthcare_fa fa-bars'))

//@And User click login
WebUI.click(findTestObject('Object Repository/Login/Page_CURA Healthcare Service/a'))

//@And On login page, user input username "John Doe"
WebUI.setText(findTestObject('Object Repository/Login/Page_CURA Healthcare Service/input_Username_txt-username'), 'John Doe')

//@And User input password "ThisIsNotAPassword"
WebUI.setEncryptedText(findTestObject('Object Repository/Login/Page_CURA Healthcare Service/input_Password_txt-password'),
	'g3/DOGG74jC3Flrr3yH+3D/yKbOqqUNM')

//@When User click button login
WebUI.click(findTestObject('Object Repository/Login/Page_CURA Healthcare Service/button_Password_btn-login'))


//@Then Verify success login
WebUI.verifyElementPresent(
	findTestObject('Object Repository/Login/Page_CURA Healthcare Service/check_hospital_readmission'),
	10 // timeout in seconds
)

WebUI.verifyElementPresent(
	findTestObject('Object Repository/Login/Page_CURA Healthcare Service/combo_facility'),
	10 // timeout in seconds
)

WebUI.verifyElementPresent(
	findTestObject('Object Repository/Login/Page_CURA Healthcare Service/visit_date'),
	10 // timeout in seconds
)

WebUI.verifyElementPresent(
	findTestObject('Object Repository/Login/Page_CURA Healthcare Service/text_comment'),
	10 // timeout in seconds
)

WebUI.verifyElementPresent(
	findTestObject('Object Repository/Login/Page_CURA Healthcare Service/btn_appointment'),
	10 // timeout in seconds
)

//Make appointment
//@Given User already on Home Page

//@And User click Make Appointment
WebUI.click(findTestObject('Object Repository/appointment/btn_appointment'))

//@And User select facilty “Hongkong CURA Healthcare Center"
//WebUI.click(findTestObject('Object Repository/appointment/combo_facility'))
//WebUI.click(findTestObject('Object Repository/appointment/option_HCHC'))

//@And User click “Apply for hospital readmission”
WebUI.click(findTestObject('Object Repository/appointment/check_hospital_readmission'))

//@And User Select Healthcare Program “Medicaid”
//WebUI.click(findTestObject('Object Repository/appointment/rd_medicaid'))

//@And User pick a date from the calendar
WebUI.setText(findTestObject('Object Repository/appointment/visit_date'), '29/08/2025')

//@And User input comments
//WebUI.setText(findTestObject('Object Repository/appointment/text_comment'), 'test komen')

//@When User click “Book Appointment
WebUI.click(findTestObject('Object Repository/appointment/btn_appointment'))


//validate visit date
// Get the error text from the element
String visitDate = WebUI.getText(findTestObject('Object Repository/appointment/lbl_vstDate'))

// Assert the text matches exactly
WebUI.verifyMatch(visitDate,
	'29/08/2025',
	false) // false = exact match, true = regex


WebUI.closeBrowser()
