package stepDefinitions

import io.cucumber.java.en.And
import io.cucumber.java.en.Given
import io.cucumber.java.en.Then
import io.cucumber.java.en.When
import dashboard.SideBar
import internal.GlobalVariable



class searchSideBarSteps {
	SideBar sideBar = new SideBar()
	
	@Given ("user berada pada halaman dashboard")
 	def user_berada_pada_halaman_dashboard() {		 
		 sideBar.onDashboard(GlobalVariable.username, GlobalVariable.password)
	 }
	 
	 @When ("user input {string} pada search sideBar")
	 def user_input_pada_search_sideBar(String keyword) {
		 sideBar.searchSideBar(keyword)
	 }
	 
	 @Then ("user klik hasil search {string} yang muncul")
	 def user_klik_hasil_search_yang_muncul(String result) {
		 sideBar.verifyResultSearch(result)
	 }
	 


}