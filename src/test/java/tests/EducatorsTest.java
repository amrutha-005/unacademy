package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.EducatorsPage;
import utils.Config;

public class EducatorsTest extends BaseTest {
    @Test
    public void educatorsPageLoadsAndScrolls() {
        EducatorsPage educators = new EducatorsPage(page, Config.get("baseUrl"));
        educators.open();
        Assert.assertTrue(educators.isHeaderVisible(), "Educators heading should be visible");
        educators.scrollThroughCards();
        Assert.assertTrue(educators.visibleLinks() > 0, "Educator page should contain links");
    }
}
