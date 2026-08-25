package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.PaymentPage;

public class PaymentMatrixTest extends BaseTest {
    @DataProvider(name="payments")
    public Object[][] payments() {
        return new Object[][] {
                {"TC062_UPI", "UPI", "SUCCESS"},
                {"TC063_DebitCard", "DEBIT_CARD", "SUCCESS"},
                {"TC064_CreditCard", "CREDIT_CARD", "SUCCESS"},
                {"TC065_NetBanking", "NET_BANKING", "SUCCESS"},
                {"TC066_InvalidCard", "INVALID_CARD", "INVALID_DETAILS"},
                {"TC067_InsufficientBalance", "INSUFFICIENT_FUNDS", "INSUFFICIENT_FUNDS"},
                {"TC068_NetworkInterruption", "NETWORK_FAILURE", "NETWORK_FAILURE"}
        };
    }

    @Test(dataProvider="payments")
    public void paymentScenario(String id, String scenario, String expected) {
        PaymentPage payment = new PaymentPage(page);
        payment.openStub(scenario);
        Assert.assertEquals(payment.result(), expected, id + " failed");
    }
}
