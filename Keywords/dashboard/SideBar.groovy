package dashboard

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.openai.models.realtime.AudioTranscription.Delay
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testobject.TestObject
import base.BasePage
import pages.LoginPage

public class SideBar extends BasePage {
	
	LoginPage loginPage = new LoginPage()

	private final TestObject Login_Button = findTestObject('Object Repository/LoginPage/login_btn')
	private final TestObject Username_Field = findTestObject('Object Repository/LoginPage/username_field')
	private final TestObject Password_Field = findTestObject('Object Repository/LoginPage/password_field')
	private final TestObject SearchField = findTestObject('Object Repository/Dashboard/SideBar/searchSideBar')
	private final TestObject imageProfile = findTestObject('Object Repository/Dashboard/profil_img')

	public void onDashboard(String username, String password) {
		loginPage.inputCredentials(username, password)
		loginPage.klikLogin()
	}

	public void searchSideBar(String content) {
		clearText(SearchField)
		WebUI.setText(SearchField, content)
	}

	public void verifyResultSearch(String result) {
		WebUI.delay(3)
		
		TestObject contentSideBar = findTestObject('Object Repository/Dashboard/SideBar/sideBar_view', [('keyword') : result])
		
		boolean isContentPresent = WebUI.verifyElementPresent(contentSideBar, 5, FailureHandling.OPTIONAL)
		if(isContentPresent) {
			click(contentSideBar)
			TestObject breadcrumbs = findTestObject('Object Repository/Dashboard/breadcrumbs_txt', [('keyword') : result])
			verifyVisible(breadcrumbs)
		}else {
			println("Content " +  result + " not found")
			verifyVisible(imageProfile)
		}
	}
}
