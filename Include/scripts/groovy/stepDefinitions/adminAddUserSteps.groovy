package stepDefinitions

import internal.GlobalVariable

import io.cucumber.java.en.And
import io.cucumber.java.en.Given
import io.cucumber.java.en.Then
import io.cucumber.java.en.When
import sideBarAdmin.AddUser


class adminAddUserSteps {
	AddUser addUser = new AddUser()

	@When("user berada pada halaman {string}")
	def user_berada_pada_halaman_admin(String Admin) {
		addUser.adminVIew(Admin)
	}

	@And("user klik button add")
	def user_klik_button_add() {
		addUser.klikAddUser()
	}

	@Then("user berhasil menambahkan user baru dengan type {string}")
	def user_berhasi_menambahkan_user_baru_dengan_type(String testType) {
	int randomNum = new Random().nextInt(9000)+1000
	String dynamicUser = "User" + randomNum
	
		// Buat variabel penampung data default
		String roleName, status
		String password = "@oktober1980"
		String employeeName = "Orange Test"
		String username = dynamicUser
		String confirmPassword = "@oktober1980"

		// Tentukan data berdasarkan testType dari Feature file
		switch (testType) {
			case "Admin Enabled":
				roleName = "Admin"
				status = "Enabled"
				break
			case "Admin Disabled":
				roleName = "Admin"
				status = "Disabled"
				break
			case "ESS Enabled":
				roleName = "ESS"
				status = "Enabled"
				break
			case "ESS Disabled":
				roleName = "ESS"
				status = "Disabled"
				break
			default:
				throw new IllegalArgumentException("Test Type tidak dikenal: " + testType)
		}

		// Panggil method-method di AddUser.groovy menggunakan data yang sudah di-mapping
		addUser.inputRoleName(roleName)
		addUser.inputStatus(status)
		addUser.inputEmployeeName(employeeName)
		addUser.inputAddUserForm(password, username, confirmPassword)
		addUser.klikButtonSave()
	}
	
	@Then("user mengosongkan {string} lalu klik save utuk melihat pesan {string}")
	 def user_mengosongkan_field_lalu_klik_save_untuk_melihat_pesan(String field, String errorMessage) {
		 switch (field) {
			 case "User Role":
			 	addUser.errorMessageUserRole()
				addUser.verifyRequiredErrorMessage(field, errorMessage)
				break
			case "Employee Name":
				addUser.errorMessageEmployeeName()
				addUser.verifyRequiredErrorMessage(field, errorMessage)
				break
			case "Status":	
				addUser.errorMessageStatus()
				addUser.verifyRequiredErrorMessage(field, errorMessage)
				break
			case "Username":
				addUser.errorMessageUsername()
				addUser.verifyRequiredErrorMessage(field, errorMessage)
				break
			case "Password":
				addUser.errorMessagePassword()
				addUser.verifyRequiredErrorMessage(field, errorMessage)
				break
			case "Confirm Password":
				addUser.errorMessageConfirmPassword()
				addUser.verifyRequiredErrorMessage(field, errorMessage)
				break
			default:
				throw new IllegalArgumentException("Test Type tidak dikenal: " + field)
		 }	 
	 }
}