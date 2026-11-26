package base

import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject

import org.openqa.selenium.WebDriver

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.checkpoint.Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.llm.keyword.LlmKeywords as LLM
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testcase.TestCase
import com.kms.katalon.core.testdata.TestData
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.driver.DriverFactory
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import com.openai.core.Timeout

import internal.GlobalVariable

class BasePage {
	
	protected static final int TIMEOUT = 10
	//WebDriver 
	protected WebDriver getDriver() {
		return DriverFactory.getWebDriver()
	}
	
	protected void clearText(TestObject object) {
		WebUI.waitForElementPresent(object, TIMEOUT, FailureHandling.STOP_ON_FAILURE)
		WebUI.click(object)
	}
	
	protected void click(TestObject object) {
		WebUI.waitForElementPresent(object, TIMEOUT, FailureHandling.STOP_ON_FAILURE)
		WebUI.click(object)
	}
	
	protected String getText(TestObject object) {
		WebUI.waitForElementPresent(object, TIMEOUT, FailureHandling.STOP_ON_FAILURE)
		return WebUI.getText(object)
	}
	
	protected void waitVisible(TestObject object) {
		WebUI.waitForElementVisible(object, TIMEOUT, FailureHandling.STOP_ON_FAILURE)
	}
	
	protected void waitNotVisible(TestObject object) {
		WebUI.waitForElementNotVisible(object, TIMEOUT, FailureHandling.STOP_ON_FAILURE)
	}
	
	protected void verifyVisible(TestObject object) {
		WebUI.verifyElementVisible(object)
	}
	
	
}
