import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.testobject.ObjectRepository as OR

WebUI.openBrowser('')
WebUI.navigateToUrl('https://automationbookstore.dev/')
WebUI.maximizeWindow()

def to = OR.findTestObject('bookstore/Book_ByH2', ['title':'Selenium'])
WebUI.verifyElementVisible(to)

WebUI.closeBrowser()
