package mii

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.webui.common.WebUiCommonHelper
import com.kms.katalon.core.webui.driver.DriverFactory

import java.awt.Robot
import java.awt.Toolkit
import java.awt.datatransfer.StringSelection
import java.awt.event.KeyEvent

import org.openqa.selenium.JavascriptExecutor
import org.openqa.selenium.WebDriver
import org.openqa.selenium.WebElement

import groovy.transform.CompileStatic

public class RobotKeyword {

	static int timeoutSecond = 60
	static int timeoutMilisecond = 1000

	/**
	 * Upload file menggunakan Robot (simulasi keyboard).
	 */
	@CompileStatic
	@Keyword
	public void uploadFileUsingRobot(TestObject object, String file) {
		WebDriver driver = DriverFactory.getWebDriver()

		try {
			WebUI.click(object)
		} catch (Exception e) {
			clickJS(object, driver)
		}

		Robot robot = new Robot()
		StringSelection path = new StringSelection(file)
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(path, null)

		robot.setAutoDelay(timeoutMilisecond)
		robot.keyPress(KeyEvent.VK_CONTROL)
		robot.keyPress(KeyEvent.VK_V)
		robot.keyRelease(KeyEvent.VK_V)
		robot.keyRelease(KeyEvent.VK_CONTROL)
		robot.keyPress(KeyEvent.VK_ENTER)
		robot.keyRelease(KeyEvent.VK_ENTER)
	}

	/**
	 * Upload file langsung menggunakan WebUI.
	 */
	@CompileStatic
	@Keyword
	public void uploadFile(TestObject object, String file) {
		WebUI.uploadFile(object, file)
	}

	/**
	 * Klik elemen menggunakan JavaScript Executor.
	 */
	private void clickJS(TestObject object, WebDriver driver) {
		WebElement element = WebUiCommonHelper.findWebElement(object, timeoutSecond)
		JavascriptExecutor executor = (JavascriptExecutor) driver
		executor.executeScript("arguments[0].click();", element)
	}
}
