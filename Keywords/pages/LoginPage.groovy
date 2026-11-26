 package pages

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.openai.models.realtime.AudioTranscription.Delay
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testobject.TestObject
import base.BasePage


class LoginPage extends BasePage {

	private final TestObject Login_Button = findTestObject('Object Repository/LoginPage/login_btn')
	private final TestObject Username_Field = findTestObject('Object Repository/LoginPage/username_field')
	private final TestObject Password_Field = findTestObject('Object Repository/LoginPage/password_field')
	private final TestObject Title_Login = findTestObject('Object Repository/LoginPage/titleLogin_txt')
	private final TestObject Required_Password = findTestObject('Object Repository/LoginPage/requiredPassword_txt')
	private final TestObject Required_Username = findTestObject('Object Repository/LoginPage/requiredUsername_txt')
	private final TestObject Invalid_Credentials = findTestObject('Object Repository/LoginPage/invalidCredentials')
	private final TestObject Title_Dashboard = findTestObject('Object Repository/Dashboard/titleDashboard_txt')
	private final TestObject User_Profile = findTestObject('Object Repository/Dashboard/profil_img')

	
	public void verifyLoginPage() {
		verifyVisible(Title_Login)
		verifyVisible(Username_Field)
		verifyVisible(Password_Field)
		verifyVisible(Login_Button)
	}
	
	
	
	public void inputCredentials(String username, String password) {

		clearText(Username_Field)
		clearText(Password_Field)

		WebUI.setText(Username_Field, username)
		WebUI.setText(Password_Field, password)
	}

	public void klikLogin() {
		click(Login_Button)
	}

	public void VerifyDashboard() {
		verifyVisible(Title_Dashboard)
		verifyVisible(User_Profile)
		String DasboardText = getText(Title_Dashboard)
		println("Objek " + DasboardText + " Ditemukan!!!")
	}


	public void verifyErrorMessage(String expected) {
		WebUI.delay(2)
		String actualMessage = ""
		if(expected == 'Invalid credentials') {
			waitVisible(Invalid_Credentials)
			actualMessage = getText(Invalid_Credentials).trim()
			println("Error Message: " + actualMessage + " Berhasil ditampilkan")
		}else if(expected == "required") {
			waitVisible(Required_Username)
			actualMessage = getText(Required_Username).trim()
			println("Error Message Username: " + actualMessage + " Berhasil ditampilkan")
		}else if(expected == "required") {
			waitVisible(Required_Password)
			actualMessage = getText(Required_Password).trim()
			println("Error Message Password: " + actualMessage + " Berhasil ditampilkan")
		}
	}


	public void verifyTestType(String testType, String expected) {
		if(testType == 'P') {
			VerifyDashboard()
		}else {
			verifyErrorMessage(expected)
			println("User masih berada di halaman login")
		}
	}
}