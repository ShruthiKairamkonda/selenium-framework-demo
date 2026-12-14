[![CI](https://github.com/ShruthiKairamkonda/selenium-framework-demo/actions/workflows/ci.yml/badge.svg)](https://github.com/ShruthiKairamkonda/selenium-framework-demo/actions/workflows/ci.yml) ![Selenium](https://img.shields.io/badge/Selenium-Java-green) ![TestNG](https://img.shields.io/badge/TestNG-Maven-blue)

# Selenium Framework Demo (Java)

## Problem
UI regression suites become flaky and hard to maintain without structure, explicit waits, and clear reporting.

## Design
Production-style Selenium WebDriver framework: Page Object Model with explicit waits (no Thread.sleep), TestNG suites, data-driven tests, screenshot-on-failure listener, Maven build, headless Chrome for CI, parallel execution, and Selenium to Playwright migration notes. Targets public demo sites only. No employer code or data.

## How to run
```bash
mvn test
```
CI compiles the test code with `mvn -B test-compile` on every push.

## Author
Shruthi Kairamkonda — QA / Quality Engineering portfolio. Clean-room demo.
