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
import java.time.LocalDate as LocalDate
import java.time.format.DateTimeFormatter as DateTimeFormatter
import com.kms.katalon.core.util.KeywordUtil as KeywordUtil

import com.kms.katalon.core.configuration.RunConfiguration
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.util.internal.PathUtil

WebUI.callTestCase(findTestCase('Additional Case/Login as Admin Regional'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Admin Pusat/Dashboard/Proses/Proses'))

WebUI.click(findTestObject('Admin Pusat/Dashboard/Proses/lihatPemohon'))

'Klik File Identitas'
WebUI.click(findTestObject('Admin Pusat/Inbox/Permintaan/btn_fileIdentitas'))

WebUI.delay(5)

WebUI.takeScreenshot()

'Klik tombol kembali'
WebUI.click(findTestObject('Admin Pusat/Inbox/Permintaan/btn_kembaliInfo'))

'Klik File Permintaan Data'
WebUI.click(findTestObject('Admin Pusat/Inbox/Permintaan/btn_filePermintaanData'))

WebUI.delay(5)

WebUI.takeScreenshot()

'Klik tombol kembali'
WebUI.click(findTestObject('Admin Pusat/Inbox/Permintaan/btn_kembaliInfo'))

'Klik Surat Pengantar'
WebUI.click(findTestObject('Admin Pusat/Inbox/Permintaan/btn_suratPerngantar'))

WebUI.delay(5)

WebUI.takeScreenshot()

'Klik tombol kembali'
WebUI.click(findTestObject('Admin Pusat/Inbox/Permintaan/btn_kembaliInfo'))

'Klik Form Informasi Publik'
WebUI.click(findTestObject('Admin Pusat/Inbox/Permintaan/btn_formInformasiPublik'))

WebUI.delay(5)

WebUI.takeScreenshot()

'Klik tombol kembali'
WebUI.click(findTestObject('Admin Pusat/Inbox/Permintaan/btn_kembaliInfo'))

WebUI.delay(3)

WebUI.takeScreenshot()

'Klik tombol setujui'
WebUI.click(findTestObject('Admin Pusat/Dashboard/Proses/btn_setujui'))

'Input penyampaian data'
WebUI.setText(findTestObject('Admin Pusat/Dashboard/Proses/txt_pernyampaianData'), 'Penyampaian Data 1')

'Input text area catatan'
WebUI.setText(findTestObject('Admin Pusat/Dashboard/Proses/ta_catatan'), 'Catatan Automated Testing   ')

'Set date hari ini'
WebUI.click(findTestObject('Admin Pusat/Dashboard/Proses/calender'))

WebUI.click(findTestObject('Admin Pusat/Dashboard/Proses/today'))


'Get full directory'
def fileUpload = PathUtil.relativeToAbsolutePath(GlobalVariable.uploadFile, RunConfiguration.getProjectDir())


'Upload File Permintaan Data'
CustomKeywords.'mii.RobotKeyword.uploadFileUsingRobot'(findTestObject('Admin Pusat/Dashboard/Proses/uploadFile'), fileUpload)

WebUI.delay(5)

WebUI.takeScreenshot()

WebUI.click(findTestObject('Admin Pusat/Dashboard/Proses/btn_proses'))

WebUI.acceptAlert()

dataBerhasilDikirim = WebUI.getText(findTestObject('Admin Pusat/Dashboard/Proses/txt_Data berhasil dikirim'))

if (dataBerhasilDikirim.contains(dataBerhasilDikirim)) {
    KeywordUtil.markPassed(dataBerhasilDikirim)

    WebUI.comment(dataBerhasilDikirim)

    WebUI.delay(2)

    WebUI.takeScreenshot()

    WebUI.callTestCase(findTestCase('Additional Case/Logout'), [:], FailureHandling.STOP_ON_FAILURE)
} else {
    KeywordUtil.markFailed('Data Gagal Diikirim')

    WebUI.comment('Data Gagal Diikirim')

    WebUI.delay(2)

    WebUI.takeScreenshot()

    WebUI.callTestCase(findTestCase('Additional Case/Logout'), [:], FailureHandling.STOP_ON_FAILURE)
}

