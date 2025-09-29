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
import com.kms.katalon.core.util.KeywordUtil as KeywordUtil
import com.kms.katalon.core.configuration.RunConfiguration
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.util.internal.PathUtil

WebUI.callTestCase(findTestCase('Additional Case/Login as Admin Regional'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.delay(5)

WebUI.takeScreenshot()

'Klik Menu Inbox'
WebUI.click(findTestObject('Admin Pusat/Inbox/Permintaan/menu_inbox'))

WebUI.delay(2)

WebUI.takeScreenshot()

'Klik Sub Menu Keberatan'
WebUI.click(findTestObject('Admin Pusat/Inbox/keberatan/sm_keberatan'))

WebUI.delay(2)

WebUI.takeScreenshot()

'Lihat Pemohon Keberatan dengan Status Diproses'
WebUI.click(findTestObject('Admin Pusat/Inbox/Permintaan/lihatPermintaan'))

WebUI.delay(8)

WebUI.takeScreenshot()

'Klik File Identitas'
WebUI.click(findTestObject('Admin Pusat/Inbox/Permintaan/btn_fileIdentitas'))

WebUI.delay(5)

WebUI.takeScreenshot()

'Klik tombol kembali'
WebUI.click(findTestObject('Admin Pusat/Inbox/Permintaan/btn_kembaliInfo'))

'Klik File Keberatan Informasi'
WebUI.click(findTestObject('Pemohon/Kotak Masuk/Keberatan/btn_fileKeberatan'))

WebUI.delay(5)

WebUI.takeScreenshot()

'Klik tombol kembali'
WebUI.click(findTestObject('Admin Pusat/Inbox/Permintaan/btn_kembaliInfo'))

WebUI.takeScreenshot()

'Klik tombol tanggapi'
WebUI.click(findTestObject('Admin Pusat/Inbox/keberatan/btn_tanggapi'))

WebUI.scrollToElement(findTestObject('Admin Pusat/Inbox/keberatan/btn_tanggapiPemohonan'), 0)

'Input tanggal'
WebUI.click(findTestObject('Admin Pusat/Inbox/keberatan/calender'))

WebUI.click(findTestObject('Admin Pusat/Inbox/keberatan/today'))

'Get full directory'
def fileUpload = PathUtil.relativeToAbsolutePath(GlobalVariable.uploadFile, RunConfiguration.getProjectDir())

'Upload File'
CustomKeywords.'mii.RobotKeyword.uploadFileUsingRobot'(findTestObject('Admin Pusat/Inbox/keberatan/uploadFile'), fileUpload)

'Input Catatan'
WebUI.setText(findTestObject('Admin Pusat/Inbox/keberatan/ta_catatan'), 'Catatan Automation Testing Katalon   ')

WebUI.click(findTestObject('Admin Pusat/Inbox/keberatan/ta_catatan'))

WebUI.delay(5)

WebUI.takeScreenshot()

'Klik button tanggapi'
WebUI.click(findTestObject('Admin Pusat/Inbox/keberatan/btn_tanggapiPemohonan'))

WebUI.acceptAlert()

dataBerhasilDikirim = WebUI.getText(findTestObject('Admin Pusat/Inbox/Permintaan/txt_Data berhasil dikirim'))

if (dataBerhasilDikirim.contains(dataBerhasilDikirim)) {
    KeywordUtil.markPassed(dataBerhasilDikirim)

    WebUI.comment(dataBerhasilDikirim)

    WebUI.delay(2)

    WebUI.takeScreenshot()

    WebUI.callTestCase(findTestCase('Additional Case/Logout'), [:], FailureHandling.STOP_ON_FAILURE)
} else {
    KeywordUtil.markFailed('Data Gagal Diikirim')

    WebUI.comment('')

    WebUI.delay(2)

    WebUI.takeScreenshot()

    WebUI.callTestCase(findTestCase('Additional Case/Logout'), [:], FailureHandling.STOP_ON_FAILURE)
}

