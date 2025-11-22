# JMeter DSL with Selenium POC

This project demonstrates how to use JMeter DSL with Selenium for performance testing, featuring a modular architecture and dynamic scenario execution.

## Features

-   **JMeter DSL**: Write performance tests using Java.
-   **Selenium Integration**: Run browser-based performance tests.
-   **Modular Scenarios**: Each test scenario is a separate class implementing `PerformanceScenario`.
-   **Automatic Discovery**: Scenarios are automatically discovered from the `com.example.jmeterdsl.scenarios` package.
-   **Dynamic Execution**: Run specific scenarios using system properties.

## Running Tests

### Run All Scenarios
Execute all discovered scenarios:
```bash
./gradlew test
```

### Run Specific Scenarios
Run only specific scenarios by name (comma-separated):
```bash
./gradlew test -DthreadGroup=search
./gradlew test -DthreadGroup=search,browse
```

### Configuration
-   **Threads**: `-Dthreads=5` (Default: 1)
-   **Iterations**: `-Diterations=2` (Default: 1)
-   **Environment**: `-Denv=dev` or `-Denv=prod` (Default: dev)

### Running PerformanceTest (Standalone)
To run the standalone `PerformanceTest` with CSV injection:
```bash
./gradlew clean test --tests "com.example.Test.PerformanceTest" -Denv=prod
```

## Adding New Scenarios

1.  Create a new class in `src/test/java/com/example/jmeterdsl/scenarios`.
2.  Implement the `PerformanceScenario` interface.
3.  Implement `getName()` (used for filtering) and `getThreadGroup()`.

The test will automatically pick up your new scenario!
