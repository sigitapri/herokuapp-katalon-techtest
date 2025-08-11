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

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import com.kms.katalon.core.webui.driver.DriverFactory
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

//class PopupHandler {
//	
//	@Keyword
//	def closePasswordPopup() {
//		WebDriver driver = DriverFactory.getWebDriver()
//		try {
//			// Wait up to 3 seconds for the popup close button
//			WebDriverWait wait = new WebDriverWait(driver, 3)
//			WebElement closeBtn = wait.until(
//				ExpectedConditions.elementToBeClickable(
//					By.cssSelector("button[aria-label='Dismiss'], div[role='dialog'] button")
//				)
//			)
//			closeBtn.click()
//			println("✅ Password breach popup detected and closed.")
//		} catch (Exception e) {
//			println("ℹ️ No password breach popup found. Continuing test.")
//		}
//	}
//}




//ChromeOptions options = new ChromeOptions()
//options.addArguments("--disable-notifications") // example if the pop-up is browser-based
//
//// Use this driver for the session
//WebDriver driver = new ChromeDriver(options)
//DriverFactory.changeWebDriver(driver)

WebUI.openBrowser('')
//Background
//@Given User already on Home Page
//driver.get("https://katalon-demo-cura.herokuapp.com/")
WebUI.navigateToUrl('https://katalon-demo-cura.herokuapp.com/')
CustomKeywords.'util.PopupHandler.closePasswordPopup'()


//@And User click side bar menu
WebUI.delay(5) // waits for 5 seconds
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

//step logout

//@Given User already on Home Page
WebUI.delay(5) // waits for 5 seconds

//@And User click side bar menu
WebUI.click(findTestObject('Object Repository/Login/Page_CURA Healthcare Service/i_CURA Healthcare_fa fa-bars'))

if (WebUI.verifyElementPresent(findTestObject('Object Repository/Login/ChromePopup_OK'), 3, FailureHandling.OPTIONAL)) {
	WebUI.click(findTestObject('Object Repository/Login/ChromePopup_OK'))
	WebUI.waitForElementNotPresent(findTestObject('Object Repository/Login/ChromePopup_OK'), 5)
}

// Make sure logout button is visible and clickable
WebUI.waitForElementVisible(findTestObject('Object Repository/Login/Page_CURA Healthcare Service/btn_logout'), 10)
WebUI.waitForElementClickable(findTestObject('Object Repository/Login/Page_CURA Healthcare Service/btn_logout'), 10)


//@When User click logout
//WebUI.click(findTestObject('Object Repository/Login/Page_CURA Healthcare Service/btn_logout'))

//@Then Verify user success logout
WebUI.delay(5) // waits for 5 seconds
WebUI.click(findTestObject('Object Repository/Login/Page_CURA Healthcare Service/btn_mk_appointment'))

WebUI.verifyElementPresent(
	findTestObject('Object Repository/Login/Page_CURA Healthcare Service/input_Username_txt-username'),
	10 // timeout in seconds
)

WebUI.verifyElementPresent(
	findTestObject('Object Repository/Login/Page_CURA Healthcare Service/input_Password_txt-password'),
	10 // timeout in seconds
)

WebUI.closeBrowser()