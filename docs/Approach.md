# Automation Approach

## Framework Selection

Playwright with Java was selected because it provides:

* Fast and reliable browser automation
* Modern locator strategy support
* Strong synchronization mechanisms
* Maintainable test implementation

## Design Pattern

The project follows the Page Object Model (POM) design pattern.

This separates:

* Test logic
* Page interactions
* Reusable functionality

## Locator Strategy

The following priority was used:

1. getByRole()
2. getByText()
3. getByTestId()

User-facing locators were preferred whenever possible.

Test IDs were used for dynamic elements such as game cells, history records, and application-specific components where user-facing locators were less suitable.

## Test Independence

Each automated test starts with a clean state by clearing local storage before execution.

This ensures:

* Repeatability
* Reliability
* Independence between tests

## Coverage Strategy

The automated suite focuses on critical business flows rather than full test case automation coverage.

Additional edge cases and exploratory scenarios are documented separately.
