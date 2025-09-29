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
import java.util.regex.Matcher as Matcher
import java.util.regex.Pattern as Pattern
import com.kms.katalon.core.configuration.RunConfiguration
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.util.internal.PathUtil

'Login sebagai Admin Regional'
WebUI.callTestCase(findTestCase('Additional Case/Login as Admin Regional'), [:], FailureHandling.STOP_ON_FAILURE)

'Klik Menu Entri'
WebUI.click(findTestObject('Admin Pusat/Permohonan/menu_entri'))

WebUI.takeScreenshot()

'Klik SubMenu Permohonan'
WebUI.click(findTestObject('Admin Pusat/Permohonan/sm_permohonan'))

'Input KTP Pemohon'
WebUI.setText(findTestObject('Admin Pusat/Permohonan/txt_KTPPemohon'), '121212128672')

'Klik tombol search untuk menampilkan identitas KTP'
WebUI.click(findTestObject('Admin Pusat/Permohonan/btn_searchKTP'))

'Input Instansi'
WebUI.setText(findTestObject('Pemohon/Pengajuan/Permohonan/txt_instansi'), 'PT Abadi Jaya')

'Klik tanggal pengajuan\r\n'
WebUI.click(findTestObject('Pemohon/Pengajuan/Permohonan/sm_pilih_tanggal'))

'Input tanggal pengajuan'
WebUI.click(findTestObject('Pemohon/Pengajuan/Permohonan/button_Today'), FailureHandling.STOP_ON_FAILURE)

'Pilih Keperluan Informasi'
WebUI.click(findTestObject('Pemohon/Pengajuan/Permohonan/slc_keperluanInformasi'))

// arahkan ke input pencarian dalam ui-select, bukan ke div
WebUI.setText(findTestObject('Pemohon/Pengajuan/Permohonan/input_keperluanInformasi_search'), 'Perorangan')

// tekan ENTER untuk memilih
WebUI.sendKeys(findTestObject('Pemohon/Pengajuan/Permohonan/input_keperluanInformasi_search'), Keys.chord(Keys.ENTER))

WebUI.takeScreenshot()

WebUI.delay(5)

'Pilih Jenis Permohonan'
WebUI.click(findTestObject('Pemohon/Pengajuan/Permohonan/slc_jenisPermohonan'))

WebUI.click(findTestObject('Pemohon/Pengajuan/Permohonan/mengetahui atau melihat'))

WebUI.takeScreenshot()

'Input Text Area Rincian Informasi'
WebUI.click(findTestObject('Pemohon/Pengajuan/Permohonan/ta_rincianInformasi'))

WebUI.setText(findTestObject('Pemohon/Pengajuan/Permohonan/ta_rincianInformasi'), 'BPJS Kesehatan - EPPID - Automated Testing - 1')
WebUI.click(findTestObject('Pemohon/Pengajuan/Permohonan/ta_rincianInformasi'))

'Input Text Area Alasan Penggunaan Informasi'
WebUI.click(findTestObject('Pemohon/Pengajuan/Permohonan/txtAlasanPenggunaanInformasi'))

WebUI.setText(findTestObject('Pemohon/Pengajuan/Permohonan/txtAlasanPenggunaanInformasi'), 'BPJS Kesehatan - EPPID - Automated Testing - 2')
WebUI.click(findTestObject('Pemohon/Pengajuan/Permohonan/txtAlasanPenggunaanInformasi'))

WebUI.takeScreenshot()

WebUI.scrollToElement(findTestObject('Pemohon/Pengajuan/Permohonan/btn_ajukanPermohonan'), 0)

'Get full directory Negative'
def fileUpload = PathUtil.relativeToAbsolutePath(GlobalVariable.uploadFileNegative, RunConfiguration.getProjectDir())

'Upload File Permintaan Data'
CustomKeywords.'mii.RobotKeyword.uploadFileUsingRobot'(findTestObject('Button Upload File/uploadFIle_permintaanData'), fileUpload)

WebUI.delay(2)

'Upload File Identitas'
CustomKeywords.'mii.RobotKeyword.uploadFileUsingRobot'(findTestObject('Button Upload File/uploadFIle_fileIdentitas'), fileUpload)

WebUI.delay(2)

'Upload File Surat Pengantar'
CustomKeywords.'mii.RobotKeyword.uploadFileUsingRobot'(findTestObject('Button Upload File/uploadFIle_suratPengantar'), fileUpload)

WebUI.delay(2)

'Upload File Formulir Informasi'
CustomKeywords.'mii.RobotKeyword.uploadFileUsingRobot'(findTestObject('Button Upload File/uploadFIle_formulirInformasiPublik'), 
    fileUpload)

WebUI.delay(5)

WebUI.takeScreenshot()

if (WebUI.verifyElementNotClickable(findTestObject('Pemohon/Pengajuan/Permohonan/btn_ajukanPermohonan'))) {
    WebUI.comment('File Upload Tidak Boleh Lebih dari 2 MB')

    WebUI.delay(2)

    WebUI.takeScreenshot()

    WebUI.callTestCase(findTestCase('Additional Case/Logout'), [:], FailureHandling.STOP_ON_FAILURE)
}

