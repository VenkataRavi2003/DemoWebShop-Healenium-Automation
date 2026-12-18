Feature: Demo Web Shop Homepage

  @regression @smoke
  Scenario: Verify homepage title
    Given user launches the Demo Web Shop application
    When user opens the homepage
    Then homepage title should be "Demo Web Shop"

  @regression @smoke
  Scenario: Verify homepage logo
    Given user launches the Demo Web Shop application
    When user opens the homepage
    Then homepage logo should be displayed


#   @temporary-failure
#   Scenario: Verify red highlighting on homepage logo
#     Given user launches the Demo Web Shop application
#     When user opens the homepage
#     Then homepage logo should not be displayed