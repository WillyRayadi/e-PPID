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
import org.openqa.selenium.WebElement as WebElement
import com.kms.katalon.core.webui.common.WebUiCommonHelper as WebUiCommonHelper

WebUI.callTestCase(findTestCase('Additional Case/Login as Anggota'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Pemohon/Monitoring/Permohonan/m_monitoring'))

WebUI.click(findTestObject('Pemohon/Monitoring/Keberatan/sm_keberatan'))

WebUI.delay(5)

WebElement element = WebUiCommonHelper.findWebElement(findTestObject('Pemohon/Monitoring/Keberatan/txt_tanggalMulai'), 30)

WebUI.executeJavaScript('arguments[0].value=\'01/01/2024\';', Arrays.asList(element))

WebUI.delay(5)

WebUI.click(findTestObject('Pemohon/Monitoring/Keberatan/txt_tanggalMulai'))

WebUI.delay(5)

WebUI.click(findTestObject('Pemohon/Monitoring/Keberatan/calender'))

WebUI.click(findTestObject('Pemohon/Monitoring/Keberatan/today'), FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Pemohon/Monitoring/Keberatan/btn_cari'))

WebUI.click(findTestObject('Pemohon/Monitoring/Keberatan/lihatKeberatan'))

WebUI.click(findTestObject('Pemohon/Monitoring/Keberatan/btn_File Identitas'))

WebUI.click(findTestObject('Pemohon/Monitoring/Keberatan/btn_kembaliInfo'))

WebUI.click(findTestObject('Pemohon/Monitoring/Keberatan/btn_File Keberatan Informasi'))

WebUI.click(findTestObject('Pemohon/Monitoring/Keberatan/btn_kembaliInfo'))

WebUI.click(findTestObject('Pemohon/Monitoring/Keberatan/btn_kembali'))

WebUI.callTestCase(findTestCase('Additional Case/Logout'), [:], FailureHandling.STOP_ON_FAILURE)

