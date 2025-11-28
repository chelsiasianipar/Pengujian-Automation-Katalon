WebUI.openBrowser('')
WebUI.enableSmartWait()
WebUI.navigateToUrl('http://automationbookstore.dev/')
WebUI.maximizeWindow()
WebUI.waitForPageLoad(15)
WebUI.waitForElementVisible(OR.findTestObject('bookstore/SearchBox'), 10)

def to = OR.findTestObject('bookstore/Book_ByH2', ['title': title])
WebUI.waitForElementVisible(to, 10)
WebUI.verifyElementVisible(to)

WebUI.closeBrowser()
 