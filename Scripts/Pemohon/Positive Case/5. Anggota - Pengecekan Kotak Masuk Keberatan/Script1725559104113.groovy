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

WebUI.callTestCase(findTestCase('Additional Case/Login as Anggota'), [:], FailureHandling.STOP_ON_FAILURE)

'Klik Menu Kotak Masuk'
WebUI.click(findTestObject('Pemohon/Kotak Masuk/Permohonan/menu_kotakMasuk'))

WebUI.delay(2)

WebUI.takeScreenshot()

'Klik Sub Menu Keberatan'
WebUI.click(findTestObject('Pemohon/Kotak Masuk/Permohonan/sm_Keberatan'))

WebUI.delay(2)

WebUI.takeScreenshot()

'Klik button lihat untuk melihat detail Keberatan'
WebUI.click(findTestObject('Pemohon/Kotak Masuk/Keberatan/lihatKeberatan'))

WebUI.delay(2)

WebUI.takeScreenshot()

'Klik tombol File Permohanan Data'
WebUI.click(findTestObject('Pemohon/Kotak Masuk/Keberatan/btn_fileIdentitas'))

WebUI.delay(5)

WebUI.takeScreenshot()

'Klik tombol kembali'
WebUI.click(findTestObject('Pemohon/Kotak Masuk/Permohonan/btn_kembaliInfo'))

WebUI.delay(2)

WebUI.takeScreenshot()

'Klik tombol File Keberatan'
WebUI.click(findTestObject('Pemohon/Kotak Masuk/Keberatan/btn_fileKeberatan'))

WebUI.delay(5)

WebUI.takeScreenshot()

'Klik tombol kembali'
WebUI.click(findTestObject('Pemohon/Kotak Masuk/Permohonan/btn_kembaliInfo'))

WebUI.delay(2)

WebUI.takeScreenshot()

'Klik tombol File'
WebUI.click(findTestObject('Pemohon/Kotak Masuk/Keberatan/btn_file'))

WebUI.delay(5)

WebUI.takeScreenshot()

WebUI.delay(2)

'Klik tombol kembali'
WebUI.click(findTestObject('Pemohon/Kotak Masuk/Permohonan/btn_kembaliInfo'))

WebUI.delay(2)

WebUI.takeScreenshot()

'Klik tombol kembali'
WebUI.click(findTestObject('Pemohon/Kotak Masuk/Keberatan/btn_kembali'))

'Logout'
WebUI.callTestCase(findTestCase('Additional Case/Logout'), [:], FailureHandling.STOP_ON_FAILURE)

