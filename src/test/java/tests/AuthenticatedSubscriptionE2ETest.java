package tests;

import base.BaseTest;
import org.testng.SkipException;
import org.testng.annotations.Test;
import pages.GoalPage;
import pages.LoginPage;
import pages.PaymentPage;
import pages.SubscriptionPage;
import utils.Config;

/**
 * Full sequence when an authorized test account + permitted payment sandbox are configured.
 * The test is intentionally guarded: it must never submit dummy data to production.
 */
public class AuthenticatedSubscriptionE2ETest extends BaseTest {
    @Test
    public void newSubscriptionEndToEnd() {
        GoalPage goal = new GoalPage(page, Config.get("baseUrl"));
        goal.open();
        goal.scrollDown(900);

        LoginPage login = new LoginPage(page);
        if (!login.hasLoginForm()) {
            login.clickLoginIfPresent();
        }

        String paymentMode = Config.get("paymentMode");
        if (Config.get("authState").isBlank() && (Config.get("username").isBlank() || Config.get("password").isBlank())) {
            throw new SkipException("Authorized login not configured. Set authState=path/to/storage-state.json or UNACADEMY_USERNAME/UNACADEMY_PASSWORD, then record the account-specific login/OTP flow if required.");
        }

        if ("stub".equalsIgnoreCase(paymentMode)) {
            // We can make the entire browser-visible payment leg deterministic while the account/login leg is configured.
            new SubscriptionPage(page, Config.get("baseUrl")).open();
            PaymentPage payment = new PaymentPage(page);
            payment.openStub("UPI");
            if (!"SUCCESS".equals(payment.result())) throw new AssertionError("Expected successful test payment");
            return;
        }

        if ("sandbox".equalsIgnoreCase(paymentMode) && !Config.get("paymentSandboxUrl").isBlank()) {
            page.navigate(Config.get("paymentSandboxUrl"));
            page.waitForTimeout(500);
            // Sandbox UI selectors should be implemented in PaymentPage after the approved sandbox flow is supplied.
            throw new SkipException("Sandbox URL configured. Add the approved sandbox payment selectors in PaymentPage before execution.");
        }

        throw new SkipException("Use paymentMode=stub for deterministic UI automation or configure an approved sandbox payment environment.");
    }
}
