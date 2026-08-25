package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.GoalPage;
import utils.Config;

public class GoalSmokeTest extends BaseTest {
    @Test
    public void goalPageAndBatchesLoad() {
        GoalPage goal = new GoalPage(page, Config.get("baseUrl"));
        goal.open();
        Assert.assertTrue(page.url().contains("/goal/gate-ese-ee-ec/JAQRK"));
        goal.scrollDown(900);
        goal.openBatches();
        Assert.assertTrue(page.url().contains("/batches"));
        Assert.assertTrue(page.locator("body").innerText().toLowerCase().contains("batch"));
    }
}
