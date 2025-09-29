import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.configuration.RunConfiguration as RunConfiguration
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys
import java.util.regex.Matcher as Matcher
import java.util.regex.Pattern as Pattern

import com.kms.katalon.core.configuration.RunConfiguration
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.util.internal.PathUtil

'Login sebagai Admin Regional'
WebUI.callTestCase(findTestCase('Additional Case/Login as Admin Regional'), [:], FailureHandling.STOP_ON_FAILURE)

'Klik Menu Pengajuan'
WebUI.click(findTestObject('Pemohon/Dashboard/menu_pengajuan'))

WebUI.takeScreenshot()

'Klik Sub Menu Keberatan'
WebUI.click(findTestObject('Pemohon/Pengajuan/Keberatan/sm_keberatan'))

WebUI.takeScreenshot()

'Input KTP Pemohon'
WebUI.setText(findTestObject('Admin Pusat/Permohonan/txt_KTPPemohon'), '121212128672')

'Klik tombol search untuk menampilkan identitas KTP'
WebUI.click(findTestObject('Admin Pusat/Permohonan/btn_searchKTP'))

'Input Instansi'
WebUI.setText(findTestObject('Pemohon/Pengajuan/Permohonan/txt_instansi'), 'PT Abadi Jaya')

'Pilih Nomor  Permintaan'
WebUI.click(findTestObject('Pemohon/Pengajuan/Keberatan/slc_nomorPermintaanInformasi'))

WebUI.click(findTestObject('Pemohon/Pengajuan/Keberatan/noPermintaanInformasi'), FailureHandling.STOP_ON_FAILURE)

'Pilih Alasan Pengajuan Keberatan'
WebUI.click(findTestObject('Pemohon/Pengajuan/Keberatan/slc_alasanPengajuanKeberatanInformasi'))

WebUI.setText(findTestObject('Pemohon/Pengajuan/Keberatan/txt_alasanPengajuanKeberatanInformasi'), 'Permohonan informasi ditolak')

WebUI.sendKeys(findTestObject('Pemohon/Pengajuan/Keberatan/txt_alasanPengajuanKeberatanInformasi'), Keys.chord(Keys.ENTER))

WebUI.takeScreenshot()

'Input Tujuan Pengajuan Keberatan'
WebUI.click(findTestObject('Pemohon/Pengajuan/Keberatan/ta_tujuanPengajuanKeberatan'))

WebUI.setText(findTestObject('Pemohon/Pengajuan/Keberatan/ta_tujuanPengajuanKeberatan'), 'Tujuan Pengajuan Keberatan   ')

WebUI.takeScreenshot()

WebUI.scrollToElement(findTestObject('Admin Pusat/Inbox/keberatan/btn_simpan'), 0)

'Get full directory'
def fileUpload = PathUtil.relativeToAbsolutePath(GlobalVariable.uploadFile, RunConfiguration.getProjectDir())

'Upload File Identitas'
CustomKeywords.'mii.RobotKeyword.uploadFileUsingRobot'(findTestObject('Pemohon/Pengajuan/Keberatan/uploadFile_identitas'), 
    fileUpload)

WebUI.delay(2)

'Upload File Formulir Keberatan'
CustomKeywords.'mii.RobotKeyword.uploadFileUsingRobot'(findTestObject('Pemohon/Pengajuan/Keberatan/uploadFile_formulirKeberatanInformasi'), 
    fileUpload)

WebUI.delay(2)

WebUI.takeScreenshot()

'Input Tujuan Pengajuan Keberatan'
WebUI.click(findTestObject('Pemohon/Pengajuan/Keberatan/ta_tujuanPengajuanKeberatan'))

WebUI.delay(5)

'Klik tombol ajukan'
WebUI.click(findTestObject('Admin Pusat/Inbox/keberatan/btn_simpan'))

WebUI.acceptAlert()

noRegisterKeberatan = WebUI.getText(findTestObject('Pemohon/Pengajuan/Keberatan/noRegisterKeberatan'))

WebUI.takeScreenshot()

GlobalVariable.noRegisterKeberatan = noRegisterKeberatan

WebUI.delay(8)

WebUI.takeScreenshot()

'Klik tombol kembali'
WebUI.click(findTestObject('Pemohon/Pengajuan/Keberatan/btn_kembali'))

WebUI.takeScreenshot()

WebUI.callTestCase(findTestCase('Additional Case/Logout'), [:], FailureHandling.STOP_ON_FAILURE)

