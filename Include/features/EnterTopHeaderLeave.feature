Feature: Direct menggunakan Top Header Leave

  Scenario Outline: User dapat menggunakan fitur top header pada halaman leave
    Given user berada pada halaman Leave
    When User klik "<headerMenu>" pada header tab
    Then Verifikasi hasil breadcrumbs yang ditampilkan

    Examples:
      | headerMenu   |
      | Apply        |
      | My Leave     |
      | Leave List   |
      | Assign Leave |
