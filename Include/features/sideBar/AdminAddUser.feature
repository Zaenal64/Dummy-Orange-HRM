Feature: Admin dapat menambahkan user dari entry point side bar

  Background:
    Given user berada pada halaman dashboard
# Positive Case

  Scenario Outline: Admin dapat menambahakn user
    When user berada pada halaman "Admin"
    And user klik button add
    Then user berhasil menambahkan user baru dengan type "<testType>"

    Examples:
      | testType       |
      | Admin Enabled  |
      | Admin Disabled |
      | ESS Enabled    |
      | ESS Disabled   |
      
        
# Negative Case

  Scenario Outline: Admin gagal menambahkan user karena field mandatory kosong
    When user berada pada halaman "Admin"
    And user klik button add
    Then user mengosongkan "<field>" lalu klik save utuk melihat pesan "<errorMessage>"

    Examples:
      | field            | errorMessage           |
      | User Role		 | Required			 	  |
      | Employee Name    | Required 			  |
      | Status			 | Required				  |
      | Username         | Required               |
      | Password         | Required               |
      | Confirm Password | Passwords do not match |
      
  
   
