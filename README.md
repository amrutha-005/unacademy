# Unacademy Java + Playwright + TestNG Automation

## Default mode (no personal data required)

The default suite uses the real public Unacademy URL:

- `https://unacademy.com`
- Chrome, visible (`headless=false`)
- Goal/batches smoke test
- Educators smoke test
- Subscription-plan smoke test
- Browser-visible payment matrix using a local deterministic **stub**

The dummy payment data is never sent to Unacademy's production payment system.

## Why login is not in the default suite

Unacademy authentication requires an account-specific OTP. The default suite intentionally does not attempt to bypass or fake production authentication. This keeps the project runnable without your personal account, OTP, card, UPI PIN, or bank credentials.

For an authorized test account, use `testng-auth.xml` and either a Playwright storage-state file or environment variables. Keep real credentials out of source control.

## Run in Eclipse

1. Import as an Existing Maven Project.
2. `Maven > Update Project`.
3. Right-click `testng.xml` -> `Run As` -> `TestNG Suite`.
4. Report: `test-output/SparkReport/Spark.html`.
5. Failure screenshots/traces: `target/artifacts/`.

## Run from Maven

```bash
mvn test -Dsurefire.suiteXmlFiles=testng.xml
```

## Optional authorized authenticated suite

```bash
mvn test -Dsurefire.suiteXmlFiles=testng-auth.xml
```

Only use an authorized test account and an approved payment sandbox for authenticated purchase/lifecycle testing.
