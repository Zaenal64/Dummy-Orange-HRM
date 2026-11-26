package stepDefinitions

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable

import io.cucumber.java.en.And
import io.cucumber.java.en.Given
import io.cucumber.java.en.Then
import io.cucumber.java.en.When
import pages.LoginPage
import dashboard.Logout


class logoutSteps {
	LoginPage loginPage = new LoginPage()
	Logout logout = new Logout()

	@Given("User input {string}, {string} dan tap button login")
	def user_input_dan_tap_button_login(String username, String password) {
		loginPage.inputCredentials(username, password)
		loginPage.klikLogin()
	}
	
	@When("User klik tombol logout")
	def user_klik_tombol_logout(){
		logout.clickLogoutButton()
	}
	
	@Then("verifikasi bahwa user telah logout dari akunnya")
	def verifikasi_bahwa_user_telah_logout_dari_akunnya() {
	loginPage.verifyLoginPage()
	}

}