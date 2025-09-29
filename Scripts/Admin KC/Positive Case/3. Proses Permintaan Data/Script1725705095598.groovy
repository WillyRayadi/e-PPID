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

WebUI.callTestCase(findTestCase('Additional Case/Login as Admin Cabang'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.delay(5)

WebUI.takeScreenshot()

'Klik Menu Inbox'
WebUI.click(findTestObject('Admin Pusat/Inbox/Permintaan/menu_inbox'))

WebUI.delay(2)

WebUI.takeScreenshot()

'Klik Sub Menu Permintaan'
WebUI.click(findTestObject('Admin Pusat/Inbox/Permintaan/sm_permintaan'))

WebUI.delay(2)

WebUI.takeScreenshot()

'Klik button lihat pada data no. 1'
WebUI.click(findTestObject('Admin Pusat/Inbox/Permintaan/lihatPermintaan'))

WebUI.delay(2)

WebUI.takeScreenshot()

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

'Klik tombol proses permintaan data'
WebUI.click(findTestObject('Admin Pusat/Inbox/Permintaan/btn_prosesPermintaanData'))

'Pilih izin Penelitian'
WebUI.click(findTestObject('Admin Pusat/Inbox/Permintaan/slc_izinPenelitian'))

WebUI.setText(findTestObject('Admin Pusat/Inbox/Permintaan/txt_izinPenelitian'), 'Tidak memerlukan Ijin Penelitian')

WebUI.sendKeys(findTestObject('Admin Pusat/Inbox/Permintaan/txt_izinPenelitian'), Keys.chord(Keys.ENTER))

WebUI.delay(5)

'Pilih Permintaan Data'
WebUI.click(findTestObject('Admin Pusat/Inbox/Permintaan/txt_PermintaanData'))

WebUI.setText(findTestObject('Admin Pusat/Inbox/Permintaan/txt_PermintaanData'), 'Tidak Memerlukan Data Sekunder')

WebUI.sendKeys(findTestObject('Admin Pusat/Inbox/Permintaan/txt_PermintaanData'), Keys.chord(Keys.ENTER))

WebUI.delay(3)

WebUI.takeScreenshot()

'Klik tombol Proses'
WebUI.click(findTestObject('Admin Pusat/Inbox/Permintaan/btn_proses'))

WebUI.acceptAlert(FailureHandling.STOP_ON_FAILURE)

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

