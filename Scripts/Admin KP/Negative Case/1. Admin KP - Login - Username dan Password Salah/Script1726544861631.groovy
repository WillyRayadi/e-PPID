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

WebUI.maximizeWindow()

WebUI.navigateToUrl(GlobalVariable.url)

WebUI.takeScreenshot()

WebUI.delay(3)

'Klik tombol Permohonan Informasi'
WebUI.click(findTestObject('Login/btn_permohonanInformasi'))

'Input Username Salah'
WebUI.setText(findTestObject('Login/txt_username'), 'abcdusernamesalah')

'Input Password Salah'
WebUI.setText(findTestObject('Login/txt_password'), '123')

'Input Captcha'
WebUI.setText(findTestObject('Login/txt_captcha'), GlobalVariable.captcha)

WebUI.delay(3)

'Klik tombol login'
WebUI.click(findTestObject('Login/btn_login'))

WebUI.delay(1)

WebUI.takeScreenshot()

if (WebUI.verifyElementPresent(findTestObject('Login/txt_username atau password salah'), 0)) {


	usernamePasswordSalah = WebUI.getText(findTestObject('Login/txt_username atau password salah'))
	
	WebUI.comment(usernamePasswordSalah)
	
	WebUI.takeScreenshot()
	
	WebUI.delay(2)
	
	WebUI.closeBrowser()
	
}

