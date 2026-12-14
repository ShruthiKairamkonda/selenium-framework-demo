# Selenium -> Playwright migration notes
- Explicit waits -> auto-waiting assertions
- Page Objects carry over; locators become role/text-based
- TestNG suites -> Playwright projects/workers
- Grid -> built-in parallelism + trace viewer
Keep Selenium where legacy browser coverage matters; migrate flaky UI suites first.
