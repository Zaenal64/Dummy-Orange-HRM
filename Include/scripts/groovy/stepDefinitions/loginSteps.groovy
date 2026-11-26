package stepDefinitions

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable

import io.cucumber.java.en.And
import io.cucumber.java.en.Given
import io.cucumber.java.en.Then
import io.cucumber.java.en.When
import pages.LoginPage



class loginSteps {
	LoginPage loginPage = new LoginPage()

	@Given("user input {string} dan {string}")
	def user_input_username_dan_password(String username, String password) {
		loginPage.inputCredentials(username, password)
	}

	@When("user klik button login")
	def user_klik_button_login() {
		loginPage.klikLogin()
	}

	@Then("verifikasi hasil login yang ditampilkan {string} dan {string}")
	def verifikasi_hasil_login_yang_ditampilkan(String testType, String expected) {
		loginPage.verifyTestType(testType, expected)
	}
}






