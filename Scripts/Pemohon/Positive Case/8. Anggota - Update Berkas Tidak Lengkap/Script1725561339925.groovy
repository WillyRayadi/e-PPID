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

import com.kms.katalon.core.configuration.RunConfiguration
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.util.internal.PathUtil

WebUI.callTestCase(findTestCase('Additional Case/Login as Anggota'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Pemohon/Dashboard/Berkas Tidak Lengkap/berkasTidakLengkap'))

WebUI.click(findTestObject('Pemohon/Dashboard/Berkas Tidak Lengkap/lihat'))

WebUI.click(findTestObject('Pemohon/Dashboard/Berkas Tidak Lengkap/btn_update'))

WebUI.click(findTestObject('Pemohon/Dashboard/Berkas Tidak Lengkap/ta_rincianInformasi'), FailureHandling.STOP_ON_FAILURE)

WebUI.setText(findTestObject('Pemohon/Dashboard/Berkas Tidak Lengkap/ta_rincianInformasi'), 'automation test')

WebUI.click(findTestObject('Pemohon/Dashboard/Berkas Tidak Lengkap/ta_alasanPenggunaanInformasi'), FailureHandling.STOP_ON_FAILURE)

WebUI.setText(findTestObject('Pemohon/Dashboard/Berkas Tidak Lengkap/ta_alasanPenggunaanInformasi'), 'automation test')

'Get full directory'
def fileUpload = PathUtil.relativeToAbsolutePath(GlobalVariable.uploadFile, RunConfiguration.getProjectDir())

CustomKeywords.'mii.RobotKeyword.uploadFileUsingRobot'(findTestObject('Pemohon/Dashboard/Berkas Tidak Lengkap/upload/upload_fileIdentitas'), 
    fileUpload)

WebUI.delay(2)

CustomKeywords.'mii.RobotKeyword.uploadFileUsingRobot'(findTestObject('Pemohon/Dashboard/Berkas Tidak Lengkap/upload/upload_fileBPJSKes'), 
    fileUpload)

WebUI.delay(2)

CustomKeywords.'mii.RobotKeyword.uploadFileUsingRobot'(findTestObject('Pemohon/Dashboard/Berkas Tidak Lengkap/upload/upload_suratPengantar'), 
    fileUpload)

WebUI.delay(2)

CustomKeywords.'mii.RobotKeyword.uploadFileUsingRobot'(findTestObject('Pemohon/Dashboard/Berkas Tidak Lengkap/upload/upload_fileInformasiPublik'), 
    fileUpload)

WebUI.delay(2)

CustomKeywords.'mii.RobotKeyword.uploadFileUsingRobot'(findTestObject('Pemohon/Dashboard/Berkas Tidak Lengkap/upload/upload_skripsi'), 
    fileUpload)

WebUI.delay(2)

CustomKeywords.'mii.RobotKeyword.uploadFileUsingRobot'(findTestObject('Pemohon/Dashboard/Berkas Tidak Lengkap/upload/upload_pedoman'), 
    fileUpload)

WebUI.delay(2)

CustomKeywords.'mii.RobotKeyword.uploadFileUsingRobot'(findTestObject('Pemohon/Dashboard/Berkas Tidak Lengkap/upload/upload_paktaIntegritas'), 
    fileUpload)

WebUI.delay(2)

WebUI.click(findTestObject('Pemohon/Dashboard/Berkas Tidak Lengkap/button_UpdateForm'))

WebUI.acceptAlert()

WebUI.click(findTestObject('Pemohon/Dashboard/Berkas Tidak Lengkap/btn_kirim'))

WebUI.setText(findTestObject('Pemohon/Dashboard/Berkas Tidak Lengkap/ta_catatan'), 'automation test')

WebUI.click(findTestObject('Pemohon/Dashboard/Berkas Tidak Lengkap/btn_kirimCatatan'))

WebUI.acceptAlert()

WebUI.callTestCase(findTestCase('Additional Case/Logout'), [:], FailureHandling.STOP_ON_FAILURE)

