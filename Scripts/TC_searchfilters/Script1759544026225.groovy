import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.testobject.ObjectRepository as OR

WebUI.openBrowser('')
WebUI.navigateToUrl('https://automationbookstore.dev/')
WebUI.maximizeWindow()
WebUI.waitForPageLoad(15)

WebUI.waitForElementVisible(OR.findTestObject('Object Repository/bookstore/SearchBox'), 10)
WebUI.setText(OR.findTestObject('Object Repository/bookstore/SearchBox'), '')
WebUI.setText(OR.findTestObject('Object Repository/bookstore/SearchBox'), 'Selenium')

WebUI.waitForElementVisible(OR.findTestObject('Object Repository/bookstore/Result_Selenium'), 10)
WebUI.verifyElementPresent(OR.findTestObject('Object Repository/bookstore/Result_Selenium'), 5)

WebUI.closeBrowser()
