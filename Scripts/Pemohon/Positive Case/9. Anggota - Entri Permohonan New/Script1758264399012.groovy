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

WebUI.openBrowser('')

WebUI.navigateToUrl('https://qc167.bpjs-kesehatan.go.id/eppid/#/home/beranda')

WebUI.click(findTestObject('Object Repository/Page_ePPID BPJS Kesehatan/button_Permohonan Informasi'))

WebUI.setText(findTestObject('Object Repository/Page_ePPID BPJS Kesehatan/input_Login_form-control no-border ng-prist_d3ebd2'), 
    '0001261000012')

WebUI.setEncryptedText(findTestObject('Object Repository/Page_ePPID BPJS Kesehatan/input_Login_form-control no-border ng-untou_1256d1'), 
    'NN8jmKmNb6fPEq3QqSo5NA==')

WebUI.setText(findTestObject('Object Repository/Page_ePPID BPJS Kesehatan/input_Login_col-sm-6 form-control ng-pristi_b90dab'), 
    'a')

WebUI.click(findTestObject('Object Repository/Page_ePPID BPJS Kesehatan/button_Log in'))

'Klik menu pengajuan\r\n'
WebUI.click(findTestObject('Object Repository/Page_ePPID BPJS Kesehatan/a_Pengajuan'))

'Klik submenu permohonan'
WebUI.click(findTestObject('Object Repository/Page_ePPID BPJS Kesehatan/a_Permohonan'))

'Input Instansi'
WebUI.setText(findTestObject('Object Repository/Page_ePPID BPJS Kesehatan/input__form-control ng-pristine ng-untouche_ea7bff'), 
    'PT Jaya Abadi Sentosa')

'Pilih Keperluan Informasi'
WebUI.click(findTestObject('Object Repository/Page_ePPID BPJS Kesehatan/button_Select'))

'Pilih Perorangan'
WebUI.click(findTestObject('Object Repository/Page_ePPID BPJS Kesehatan/div_Perorangan'))

WebUI.click(findTestObject('Object Repository/Page_ePPID BPJS Kesehatan/button_Select'))

'Pilih jenis permohonan'
WebUI.click(findTestObject('Object Repository/Page_ePPID BPJS Kesehatan/div_Mengetahui atau Melihat'))

WebUI.setText(findTestObject('Object Repository/Page_ePPID BPJS Kesehatan/div_pre_taTextElement6143371084138445'), '<p style="">Entry permohonan anggota - 1</p>')

WebUI.click(findTestObject('Object Repository/Page_ePPID BPJS Kesehatan/p_Entry permohonan anggota - 1'))

WebUI.setText(findTestObject('Object Repository/Page_ePPID BPJS Kesehatan/div_pre_taTextElement6054724422627826'), '<p>Entry permohonan anggota - 2</p>')

WebUI.click(findTestObject('Object Repository/Page_ePPID BPJS Kesehatan/label_Choose file'))

WebUI.click(findTestObject('Object Repository/Page_ePPID BPJS Kesehatan/label_Choose file'))

WebUI.click(findTestObject('Object Repository/Page_ePPID BPJS Kesehatan/label_Choose file'))

WebUI.click(findTestObject('Object Repository/Page_ePPID BPJS Kesehatan/label_Choose file'))

WebUI.click(findTestObject('Object Repository/Page_ePPID BPJS Kesehatan/button_AJUKAN PERMOHONAN'))