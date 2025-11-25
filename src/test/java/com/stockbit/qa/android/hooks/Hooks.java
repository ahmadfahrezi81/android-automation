package com.stockbit.qa.android.hooks;

import com.stockbit.qa.android.utils.DriverManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks {

    private static boolean isFirstScenarioInFeature = true;

    /**
     * Runs before each scenario
     * Only resets the app for the FIRST scenario in a feature
     * Subsequent scenarios in the same feature will keep the app state
     */
    @Before
    public void beforeScenario(Scenario scenario) {
        System.out.println("========================================");
        System.out.println("Starting Scenario: " + scenario.getName());
        System.out.println("Tags: " + scenario.getSourceTagNames());
        System.out.println("========================================");

        if (isFirstScenarioInFeature) {
            System.out.println("🔄 First scenario in feature - initializing fresh driver session");
            
            // Get driver instance
            DriverManager.getDriver();
            
            // Terminate the app first to ensure clean state
            try {
                System.out.println("🧹 Terminating app to ensure clean state...");
                DriverManager.getDriver().terminateApp("com.saucelabs.mydemoapp.android");
                Thread.sleep(1000); // Wait for termination
                System.out.println("✓ App terminated");
                
                // Relaunch the app
                System.out.println("🚀 Launching app...");
                DriverManager.getDriver().activateApp("com.saucelabs.mydemoapp.android");
                Thread.sleep(3000); // Wait for app to load
                System.out.println("✓ App launched and ready");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            
            isFirstScenarioInFeature = false;
        } else {
            System.out.println("♻️  Reusing existing driver session - app state preserved");
            // Just ensure driver exists, don't recreate
            DriverManager.getDriver();
        }
    }

    /**
     * Runs after each scenario
     * Does NOT quit the driver - keeps it alive for the next scenario
     */
    @After
    public void afterScenario(Scenario scenario) {
        System.out.println("========================================");
        System.out.println("Finished Scenario: " + scenario.getName());
        System.out.println("Status: " + scenario.getStatus());
        System.out.println("========================================");
        
        // Don't quit driver here - let it continue to next scenario
    }

    /**
     * Runs after all scenarios in the test suite
     * This is called by the test runner's @AfterClass
     */
    public static void afterAllScenarios() {
        System.out.println("🏁 All scenarios completed - quitting driver");
        DriverManager.quitDriver();
        isFirstScenarioInFeature = true; // Reset for next run
    }
}
