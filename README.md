# coverage-playground

A tiny Java project to explore code coverage on GitHub and Codecov.

Some code is left without tests on purpose, so coverage is not 100%:

- `MergeRetryService.shouldRetry`: the "max attempts reached" path never runs.
- `MergeRetryService.describe`: no test calls it.

## Run locally

```bash
mvn verify
```

The coverage report is written to:

- `target/site/jacoco/jacoco.xml` (for tools)
- `target/site/jacoco/index.html` (open in a browser)
