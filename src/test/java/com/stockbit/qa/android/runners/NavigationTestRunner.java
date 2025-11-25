package com.stockbit.qa.android.runners;

import com.stockbit.qa.android.hooks.Hooks;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.AfterClass;
import org.junit.runner.RunWith;

/**
 * Test Runner specifically for Navigation-related tests
 * Run this to execute only tests tagged with @navigation
 */
@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"com.stockbit.qa.android.steps", "com.stockbit.qa.android.hooks"},
        tags = "@navigation",  // Only run tests tagged with @navigation
        plugin = {
                "pretty",
                "html:target/cucumber-reports-navigation.html",
                "json:target/cucumber-navigation.json"
        },
        monochrome = true
)
public class NavigationTestRunner {
    
    @AfterClass
    public static void tearDown() {
        Hooks.afterAllScenarios();
    }
}
