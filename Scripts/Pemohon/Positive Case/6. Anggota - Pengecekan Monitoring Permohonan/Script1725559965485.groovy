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

//WebUI.click(findTestObject('Pemohon/Monitoring/Permohonan/sm_pemohon'))
not_run: WebUI.waitForElementVisible(findTestObject('Object Repository/Pemohon/Monitoring/Permohonan/sm_pemohon'), 30)

WebUI.click(findTestObject('Pemohon/Monitoring/Permohonan/span_Permohonan_new'))

WebUI.delay(5)

WebElement element = WebUiCommonHelper.findWebElement(findTestObject('Pemohon/Monitoring/Permohonan/txt_tanggalMulai_New'), 
    30)

WebUI.executeJavaScript('arguments[0].value=\'01/01/2024\';', Arrays.asList(element))

WebUI.delay(5)

WebUI.click(findTestObject('Pemohon/Monitoring/Permohonan/txt_tanggalMulai_New'))

WebUI.delay(5)

WebUI.click(findTestObject('Pemohon/Monitoring/Permohonan/btn_cari'))

WebUI.click(findTestObject('Pemohon/Monitoring/Permohonan/lihatPemohon'))

WebUI.click(findTestObject('Pemohon/Monitoring/Permohonan/btn_fileIdentitas'))

WebUI.click(findTestObject('Pemohon/Monitoring/Permohonan/btn_kembaliInfo'))

WebUI.click(findTestObject('Pemohon/Monitoring/Permohonan/btn_File Permintaan Data'))

WebUI.click(findTestObject('Pemohon/Monitoring/Permohonan/btn_kembaliInfo'))

WebUI.click(findTestObject('Pemohon/Monitoring/Permohonan/btn_Surat Pengantar'))

WebUI.click(findTestObject('Pemohon/Monitoring/Permohonan/btn_kembaliInfo'))

WebUI.click(findTestObject('Pemohon/Monitoring/Permohonan/btn_Form Informasi Publik'))

WebUI.click(findTestObject('Pemohon/Monitoring/Permohonan/btn_kembaliInfo'))

WebUI.click(findTestObject('Pemohon/Monitoring/Permohonan/btn_kembali'))

WebUI.callTestCase(findTestCase('Additional Case/Logout'), [:], FailureHandling.STOP_ON_FAILURE)

