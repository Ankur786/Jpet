Feature: Job Test

  Scenario Outline: Job Scenario
    Given I am a "<type>" tester
    When I apply for a job
    Then I got "<salary>" paid job
    And I am "<satisfaction>" satisfied with my salary
    But my parents are "<parents>" satisfied

    Examples:
      | type   | salary | satisfaction | parents |
      | manual | highly | very         | not     |
      | automation | medium | ok     | yes     |
      | API | highly | very     | Yes     |
