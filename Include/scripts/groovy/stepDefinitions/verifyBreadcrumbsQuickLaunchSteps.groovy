 package stepDefinitions

import io.cucumber.java.en.And
import io.cucumber.java.en.Given
import io.cucumber.java.en.Then
import io.cucumber.java.en.When
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable
import dashboard.QuickLaunch


class verifyBreadcrumbsQuickLaunchSteps {
	QuickLaunch quickLaunch = new QuickLaunch()
	
	@When("User klik {string} pada halaman dashboard")
	def User_klik_pada_halaman_dashboard(String CardNames) {
		quickLaunch.klikCardLaunch(CardNames)
	}
	
	
	@Then("Verifikasi hasil halaman yang dituju")
	def Verifikasi_hasil_halaman_yang_dituju() {
		quickLaunch.verifyBreadcrumbsQucikLaunch()
	}
	

}