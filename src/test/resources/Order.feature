Feature: Order API

  Scenario: Create a new order via REST
    Given the order API is up
    When I send a POST request to "/api/orders" with customerName "Levi" and total 1500.0
    Then the response status should be 201