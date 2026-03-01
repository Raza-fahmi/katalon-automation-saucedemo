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

WebUI.callTestCase(findTestCase('Main Test Cases/addToCart/add-to-cart'), [:])

WebUI.click(findTestObject('cart/Page_Swag Labs/button_Checkout'))

WebUI.sendKeys(findTestObject('checkout-1/Page_Swag Labs/field_firstName'), 'Reza')

WebUI.sendKeys(findTestObject('checkout-1/Page_Swag Labs/field-lastName'), 'Pahlevi')

WebUI.sendKeys(findTestObject('checkout-1/Page_Swag Labs/field-postalCode'), '12345')

WebUI.click(findTestObject('checkout-1/Page_Swag Labs/button-continue'))

WebUI.click(findTestObject('checkout-2/Page_Swag Labs/button_Finish'))

WebUI.click(findTestObject('checkout-3/Page_Swag Labs/button_Back Home'))

WebUI.closeBrowser()

