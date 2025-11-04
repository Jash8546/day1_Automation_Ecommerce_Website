package com.automationpractice.steps;

import com.automationpractice.browserfactory.ManageBrowser;
import com.automationpractice.propertyreader.PropertyReader;
import com.automationpractice.utility.Utility;
import io.cucumber.java.*;

public class Hooks extends Utility {

    @BeforeAll
    public static void setUp() {
        String browser = PropertyReader.getInstance().getProperty("browser");
        ManageBrowser.selectBrowser(browser);
    }

    @AfterAll
    public static void tearDown() {
        ManageBrowser.closeBrowser();
    }
}
