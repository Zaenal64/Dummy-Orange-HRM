Feature: login menggunakan example data

  Scenario Outline: User dapat login ketika menggunakan valid credentials
    Given user input "<username>" dan "<password>"
    When user klik button login
    Then verifikasi hasil login yang ditampilkan "<testType>" dan "<expected>"

    Examples:
      | testType | username | password | expected              |
      | P        | Admin    | admin123 |                       |
      | N        | Admin123 | admin    | 'Invalid credentials' |
      | N        | Admin    |          | 'required'            |
      | N        |          | admin123 | 'required'            |
