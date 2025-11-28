import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.testobject.ObjectRepository as OR
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType

WebUI.openBrowser('')
WebUI.navigateToUrl('https://automationbookstore.dev/')
WebUI.maximizeWindow()
WebUI.waitForPageLoad(15)
WebUI.enableSmartWait()

// Tunggu elemen penanda halaman siap (search bar / teks judul)
TestObject ready = new TestObject().addProperty(
  'xpath', ConditionType.EQUALS,
  "//*[@id='searchBar' or @id='search' or contains(.,'Automation Bookstore')]"
)
WebUI.waitForElementVisible(ready, 10)

// Verify 1 buku dengan Test Object parameterized
def to = OR.findTestObject('bookstore/Book_ByH2', ['title': 'Selenium'])
WebUI.waitForElementVisible(to, 10)
WebUI.verifyElementVisible(to)

WebUI.closeBrowser()
