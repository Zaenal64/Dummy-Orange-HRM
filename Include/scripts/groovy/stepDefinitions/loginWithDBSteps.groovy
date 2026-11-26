package stepDefinitions


import com.kms.katalon.core.testdata.TestData
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import internal.GlobalVariable
import io.cucumber.java.en.And
import io.cucumber.java.en.Given
import io.cucumber.java.en.Then
import io.cucumber.java.en.When
import pages.LoginPage


class loginWithDBSteps{
	
	LoginPage loginPageDB = new LoginPage()
	TestData dbData = findTestData('Data Files/DB_mySql/login_DB')

	@Given("user berada pada halaman login")
	def user_berada_pada_halaman_login(){
		loginPageDB.verifyLoginPage()
	}
	
	@When ("user input credentials berdasarkan nomor {int}")
	def user_input_credentials_berdasarkan_nomor(int rowIndex) {
		String username = dbData.getValue('username', rowIndex)
		String password = dbData.getValue('password', rowIndex)
		
		loginPageDB.inputCredentials(username, password)
		loginPageDB.klikLogin()
		
	}
	
	@Then ("user dapat verifikasi hasil yang di tampilkan sesuai nomor {int}")
	def user_dapat_verifikasi_hasil_yang_di_tampilkan_sesuai_nomor(int rowIndex) {
		String testType = dbData.getValue('testType', rowIndex)
		String expected = dbData.getValue('expected', rowIndex)
		
		loginPageDB.verifyTestType(testType, expected)
	}
}
