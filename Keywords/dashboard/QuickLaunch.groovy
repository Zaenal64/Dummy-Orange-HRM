package dashboard

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.openai.models.realtime.AudioTranscription.Delay
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testobject.TestObject
import base.BasePage

import internal.GlobalVariable

class QuickLaunch extends BasePage{


	public void klikCardLaunch(String cardNames){
		WebUI.delay(3)
		TestObject quickLaunch = findTestObject('Object Repository/Dashboard/quickLaunch_txt', [('cardNames') : cardNames])

		boolean isContentPresent = WebUI.verifyElementPresent(quickLaunch, 5, FailureHandling.OPTIONAL)
		if(isContentPresent) {
			verifyVisible(quickLaunch)
			click(quickLaunch)
			verifyBreadcrumbsQucikLaunch()
		}else {
			println("Quick launch '${cardNames}' not found")
		}
	}


	public void verifyBreadcrumbsQucikLaunch() {
		WebUI.delay(2)
		TestObject breadcrumbs = findTestObject('Object Repository/Dashboard/breadcrumbsQuick_txt')
		boolean isBreadcrumbsPresent = WebUI.verifyElementPresent(breadcrumbs, 3, FailureHandling.OPTIONAL)
		if (isBreadcrumbsPresent) {
			String breadcrumbText = WebUI.getText(breadcrumbs).trim()
			println("Appear Breadcrumbs: " + breadcrumbText)
		} else {
			println("The user cannot successfully access Quick Launch")
		}
	}
}
