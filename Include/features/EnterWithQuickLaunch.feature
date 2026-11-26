Feature: Direct halaman menggunakan quick launch

  Background:
    Given user berada pada halaman dashboard

  Scenario Outline: User dapat menggunakan fitur quick launch
    When User klik "<cardNames>" pada halaman dashboard
    Then Verifikasi hasil halaman yang dituju

    Examples:
      | cardNames    |
      | Assign Leave |
      | Leave List   |
      | Timesheets   |
      | Apply Leave  |
      | My Leave     |
      | My Timesheet |
