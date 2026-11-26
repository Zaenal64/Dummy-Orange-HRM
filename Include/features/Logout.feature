Feature: logout akun

  Background:
    Given User input "Admin", "admin123" dan tap button login

Scenario: User dapat logout akun
    When User klik tombol logout
    Then verifikasi bahwa user telah logout dari akunnya
