import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.testobject.ObjectRepository as OR

WebUI.openBrowser('')
WebUI.navigateToUrl('https://automationbookstore.dev/')
WebUI.maximizeWindow()
WebUI.waitForPageLoad(15)

// tunggu minimal 1 buku terlihat (pakai TO dari Object Repository)
WebUI.waitForElementVisible(OR.findTestObject('bookstore/Book_ByDataTitle'), 15)

// ambil semua elemen buku dan cetak judulnya
def els = WebUI.findWebElements(OR.findTestObject('bookstore/Book_ByDataTitle'), 10)
println("Total buku: " + els.size())
for (int i = 0; i < els.size(); i++) {
    println((i + 1) + ". " + els[i].getAttribute('data-title'))
}

WebUI.closeBrowser()
