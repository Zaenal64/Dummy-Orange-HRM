Feature: Login menggunakan database MySql

  Scenario Outline: User dapat login menggunakan data dari MySql
    Given user berada pada halaman login
    When user input credentials berdasarkan nomor <rowIndex>
    Then user dapat verifikasi hasil yang di tampilkan sesuai nomor <rowIndex>

    Examples:
      | rowIndex |
      | 1        |
      | 2        |
      | 3        |
      | 4        |
      | 5        |
