Feature: Search pada side Bar

  Scenario Outline: User dapat search pada sideBar
    Given user berada pada halaman dashboard
    When user input "<keyword>" pada search sideBar
    Then user klik hasil search "<keyword>" yang muncul

    Examples:
      | keyword           |
      | Admin             |
      | PIM               |
      | Leave             |
      | Time              |
      | Recruitment       |
      | Performance       |
      | Dashboard         |
      | Directory         |
      | Claim             |
      | Buzz              |
      | Manchester United |
