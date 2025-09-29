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
import com.kms.katalon.core.util.internal.PathUtil as PathUtil
import com.kms.katalon.core.webui.driver.DriverFactory as DriverFactory
import org.openqa.selenium.JavascriptExecutor as JavascriptExecutor

'Login sebagai Pemohon'
WebUI.callTestCase(findTestCase('Additional Case/Login as Anggota'), [:], FailureHandling.STOP_ON_FAILURE)

'Klik Menu Pengajuan'
WebUI.click(findTestObject('Pemohon/Dashboard/menu_pengajuan'))

WebUI.takeScreenshot()

'Klik Sub Menu Permohonan'
WebUI.click(findTestObject('Pemohon/Dashboard/subMenu_permohonan'))

WebUI.takeScreenshot()

'Input Instansi'
WebUI.setText(findTestObject('Pemohon/Pengajuan/Permohonan/txt_instansi'), 'Testing PT Jaya Abadi')

'Pilih Keperluan Informasi'
WebUI.click(findTestObject('Pemohon/Pengajuan/Permohonan/slc_keperluanInformasi'))

WebUI.setText(findTestObject('Pemohon/Pengajuan/Permohonan/txt_keperluanInformasi'), 'Instansi')

WebUI.sendKeys(findTestObject('Pemohon/Pengajuan/Permohonan/txt_keperluanInformasi'), Keys.chord(Keys.ENTER))

WebUI.takeScreenshot()

WebUI.delay(5)

'Pilih Jenis Permohonan'
WebUI.click(findTestObject('Pemohon/Pengajuan/Permohonan/slc_jenisPermohonan'))

WebUI.click(findTestObject('Pemohon/Pengajuan/Permohonan/mengetahui atau melihat'))

WebUI.takeScreenshot()

'Input Rincian Informasi'
WebUI.click(findTestObject('Pemohon/Pengajuan/Permohonan/ta_rincianInformasi'))

WebUI.setText(findTestObject('Pemohon/Pengajuan/Permohonan/ta_rincianInformasi'), 'BPJS Kesehatan - EPPID - Automated Testing - 1 ')
WebUI.click(findTestObject('Pemohon/Pengajuan/Permohonan/ta_rincianInformasi'))

'Input Alasan Penggunaan Informasi'
WebUI.click(findTestObject('Pemohon/Pengajuan/Permohonan/txtAlasanPenggunaanInformasi'))

WebUI.setText(findTestObject('Pemohon/Pengajuan/Permohonan/txtAlasanPenggunaanInformasi'), 'BPJS Kesehatan - EPPID - Automated Testing - 2')
WebUI.click(findTestObject('Pemohon/Pengajuan/Permohonan/txtAlasanPenggunaanInformasi'))

WebUI.takeScreenshot()

//WebUI.scrollToElement(findTestObject('Pemohon/Pengajuan/Permohonan/btn_ajukanPermohonan'), 0)
// Gunakan langsung absolute path dari GlobalVariable
String fileUpload = GlobalVariable.uploadFilePositive

// Upload file 1
CustomKeywords.'mii.RobotKeyword.uploadFileUsingRobot'(findTestObject('Button Upload File/uploadFIle_permintaanData'), fileUpload)

WebUI.delay(2)

// Upload file 2
CustomKeywords.'mii.RobotKeyword.uploadFileUsingRobot'(findTestObject('Button Upload File/uploadFIle_fileIdentitas'), fileUpload)

WebUI.delay(2)

// Upload file 3
CustomKeywords.'mii.RobotKeyword.uploadFileUsingRobot'(findTestObject('Button Upload File/uploadFIle_suratPengantar'), fileUpload)

WebUI.delay(2)

// Upload file 4
CustomKeywords.'mii.RobotKeyword.uploadFileUsingRobot'(findTestObject('Button Upload File/uploadFIle_formulirInformasiPublik'), 
    fileUpload)

//'Get full directory'
//def fileUpload = PathUtil.relativeToAbsolutePath(GlobalVariable.uploadFile, RunConfiguration.getProjectDir())
//
//CustomKeywords.'mii.RobotKeyword.uploadFileUsingRobot'(findTestObject('Button Upload File/uploadFIle_permintaanData'), fileUpload)
//
//WebUI.delay(2)
//
//CustomKeywords.'mii.RobotKeyword.uploadFileUsingRobot'(findTestObject('Button Upload File/uploadFIle_fileIdentitas'), fileUpload)
//
//WebUI.delay(2)
//
//CustomKeywords.'mii.RobotKeyword.uploadFileUsingRobot'(findTestObject('Button Upload File/uploadFIle_suratPengantar'), fileUpload)
//
//WebUI.delay(2)
//
//CustomKeywords.'mii.RobotKeyword.uploadFileUsingRobot'(findTestObject('Button Upload File/uploadFIle_formulirInformasiPublik'), 
//    fileUpload)
WebUI.takeScreenshot()

WebUI.delay(10)

WebUI.click(findTestObject('Pemohon/Pengajuan/Permohonan/ta_rincianInformasi'), FailureHandling.STOP_ON_FAILURE)

WebUI.sendKeys(findTestObject('Pemohon/Pengajuan/Permohonan/ta_rincianInformasi'), Keys.chord(Keys.BACK_SPACE))

WebUI.takeScreenshot()

// Pastikan tombol sudah aktif
WebUI.waitForElementClickable(findTestObject('Pemohon/Pengajuan/Permohonan/btn_ajukanPermohonan'), 30)

WebUI.click(findTestObject('Pemohon/Pengajuan/Permohonan/btn_ajukanPermohonan'))

WebUI.acceptAlert()

WebUI.delay(10)

WebUI.takeScreenshot()

notification = WebUI.getText(findTestObject('Pemohon/Pengajuan/Permohonan/noPermintaan'))

def pattern = Pattern.compile('\\d{2}/[A-Z]{4}/\\d{4}' // Pola untuk angka, huruf besar, dan angka
    )

def matcher = pattern.matcher(notification)

if (matcher.find()) {
    def substring = matcher.group()

    println(substring)

    GlobalVariable.noPermintaan = substring

    WebUI.comment(GlobalVariable.noPermintaan)
}

WebUI.click(findTestObject('Pemohon/Pengajuan/Permohonan/btn_kembali'))

WebUI.callTestCase(findTestCase('Additional Case/Logout'), [:], FailureHandling.STOP_ON_FAILURE)

