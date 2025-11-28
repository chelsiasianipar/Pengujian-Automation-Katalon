import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.testobject.ObjectRepository as OR

WebUI.openBrowser('')
WebUI.navigateToUrl('https://automationbookstore.dev/')
WebUI.maximizeWindow()
WebUI.waitForPageLoad(15)

WebUI.waitForElementVisible(OR.findTestObject('bookstore/SearchBox'), 10)
WebUI.setText(OR.findTestObject('bookstore/SearchBox'), 'english')
WebUI.delay(1)

// hasil harus kosong → tile pertama tidak ada
WebUI.verifyElementNotPresent(OR.findTestObject('bookstore/AnyTileFirst'), 5)

WebUI.closeBrowser()
