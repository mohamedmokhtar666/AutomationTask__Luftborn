Feature: eBay Search and Filter

  Scenario: Search for car and filter by transmission
    Given Open eBay website
    When Search for 'mazda mx-5'
    Then Validate the results obtained
    When filter using 'Manual' Transmission
    Then Validate 'Manual' filter applied