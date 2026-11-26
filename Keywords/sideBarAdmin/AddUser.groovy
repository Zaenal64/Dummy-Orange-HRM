package sideBarAdmin

import base.BasePage

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.openai.models.realtime.AudioTranscription.Delay
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testobject.TestObject

import org.junit.After
import org.openqa.selenium.Keys
import com.kms.katalon.core.testobject.ConditionType

import internal.GlobalVariable

public class AddUser extends BasePage {

	private final TestObject AddUserButton = findTestObject('Object Repository/Dashboard/SideBar/admin_view/addUser_btn')
	private final TestObject DropdownUserRole_field = findTestObject('Object Repository/Dashboard/SideBar/admin_view/dropdownUserRole')
	private final TestObject DropdownStatus_field = findTestObject('Object Repository/Dashboard/SideBar/admin_view/dropdownStatus')
	private final TestObject Password_field = findTestObject('Object Repository/Dashboard/SideBar/admin_view/password_field')
	private final TestObject ConfirmPassword_field = findTestObject('Object Repository/Dashboard/SideBar/admin_view/confirmPassword_field')
	private final TestObject Username_field = findTestObject('Object Repository/Dashboard/SideBar/admin_view/username_field')
	private final TestObject Employee_field = findTestObject('Object Repository/Dashboard/SideBar/admin_view/employeeName_field')
	private final TestObject SaveUserButton = findTestObject('Object Repository/Dashboard/SideBar/admin_view/saveAddUser_btn')
	private final TestObject AlertSuccessAddUser = findTestObject('Object Repository/Dashboard/SideBar/admin_view/AlertSuccessAddUser')
	private final TestObject RequiredPassword = findTestObject('Object Repository/Dashboard/SideBar/admin_view/requiredPassword_txt')
	private final TestObject RequiredUsername = findTestObject('Object Repository/Dashboard/SideBar/admin_view/requiredUsername_txt')
	private final TestObject RequiredConfirmPassword = findTestObject('Object Repository/Dashboard/SideBar/admin_view/requiredConfirmPassword_txt')
	private final TestObject RequiredUserRole = findTestObject('Object Repository/Dashboard/SideBar/admin_view/requiredUserRole_txt')
	private final TestObject RequiredStatus = findTestObject('Object Repository/Dashboard/SideBar/admin_view/requiredStatus_txt')
	private final TestObject RequiredEmployeeName = findTestObject('Object Repository/Dashboard/SideBar/admin_view/required_EmployeeName')
	
 
	public void adminVIew(String Admin) {
		WebUI.delay(3)
		TestObject contentSideBar = findTestObject('Object Repository/Dashboard/SideBar/sideBar_view', [('keyword') : Admin])
		click(contentSideBar)
	}

	public void klikAddUser() {
		waitVisible(AddUserButton)
		click(AddUserButton)
	}

	public void inputRoleName(String roleName) {
		click(DropdownUserRole_field)
		TestObject ListUserRole = findTestObject('Object Repository/Dashboard/SideBar/admin_view/listUserRole', [('roleName') : roleName])
		click(ListUserRole)
		println("User Role yang dipilih: " + roleName)
	}

	public void inputStatus(String status) {
		WebUI.delay(1)
		click(DropdownStatus_field)
		TestObject ListStatus = findTestObject('Object Repository/Dashboard/SideBar/admin_view/listStatus', [('status') : status])
		click(ListStatus)
		println("Status yang dipilih: "+ status)
	}

	public void inputAddUserForm(String password, String username, String confirmPassword) {
		int randomInt = new Random().nextInt(9000) + 1000
		String randomUsername = username + randomInt
		
		clearText(Password_field)
		clearText(Username_field)
		clearText(ConfirmPassword_field)

		WebUI.setText(Password_field, password)
		WebUI.setText(Username_field, randomUsername)
		WebUI.setText(ConfirmPassword_field, confirmPassword)
	}

	public void inputEmployeeName(String employeeName) {
		clearText(Employee_field)
		WebUI.setText(Employee_field, employeeName)

		// Tunggu autocomplete suggestion list dari OrangeHRM muncul
		WebUI.delay(2)

		// Pilih opsi pertama yang muncul pada list suggestion
		WebUI.sendKeys(Employee_field, Keys.chord(Keys.ARROW_DOWN))
		WebUI.sendKeys(Employee_field, Keys.chord(Keys.ENTER))

		println("Employee Name yang diinputkan: " + employeeName)
	}
	
	public void klikButtonSave() {
		waitVisible(SaveUserButton)
		click(SaveUserButton)
		waitVisible(AlertSuccessAddUser)
	}
	
	public void errorMessageUserRole() {
		//Clear User role
		click(DropdownUserRole_field)
		WebUI.sendKeys(DropdownUserRole_field, Keys.chord(Keys.TAB))
		click(SaveUserButton)
	}
	
	public void errorMessageStatus() {
		//Clear Status
		click(DropdownStatus_field)
		WebUI.sendKeys(DropdownStatus_field, Keys.chord(Keys.TAB))
		click(SaveUserButton)
	}
	
	public void errorMessageEmployeeName() {
		//Clear EmployeeName
		click(Employee_field)
		WebUI.sendKeys(DropdownStatus_field, Keys.chord(Keys.TAB))
		click(SaveUserButton)
		
	}
	
	public void errorMessageUsername() {
		//Clear username
		click(Username_field)
		WebUI.sendKeys(Username_field, Keys.chord(Keys.TAB))
		click(SaveUserButton)
	}
	
	public void errorMessagePassword() {
		//Clear username
		click(Password_field)
		WebUI.sendKeys(Password_field, Keys.chord(Keys.TAB))
		click(SaveUserButton)
	}
	
	public void errorMessageConfirmPassword() {
		//Clear username
		click(ConfirmPassword_field)
		WebUI.sendKeys(ConfirmPassword_field, Keys.chord(Keys.TAB))
		click(SaveUserButton)
	}
	
	public void verifyRequiredErrorMessage(String Field, String ErrorMessage) {
		
		//Dynamic Xpath error Message
		String xpathError = "//label[text()='${Field}']/ancestor::div[contains(@class,'oxd-input-group')]//span[contains(@class,'oxd-input-field-error-message')]"
		
		//menyiapkan wadah kosong agar dapat digunakan (seperti baris 151)
		TestObject dynamicErrorObj = new TestObject("dynamicErrorMessage_${Field}")
		dynamicErrorObj.addProperty("xpath", ConditionType.EQUALS, xpathError)
		
		//Verifikasi pesan error yang tampil
		verifyVisible(dynamicErrorObj)
		
		//Membandingkan error message yang tampil(actual) dengan yang ada di feature(expected)
		String actualErrorMessage = WebUI.getText(dynamicErrorObj)
		//Menggunakan false karena ingin membadingkan sesuai dengan feature, menggunakan true jika case dinamis
		WebUI.verifyMatch(actualErrorMessage, ErrorMessage, false)
		
		println("Error message pada field '${Field}' terverifikasi: '${ErrorMessage}'")
		
	}
	  

	
	/*
	 * 
	 *       | Leave List   |
      | Timesheets   |
      | Apply Leave  |
      | My Leave     |
      | My Timesheet |
	 * */
	 
	 
}
