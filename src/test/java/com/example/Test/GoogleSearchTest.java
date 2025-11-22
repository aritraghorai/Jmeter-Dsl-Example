package com.example.Test;

import org.apache.jmeter.testelement.ThreadListener;
import org.openqa.selenium.By;
import java.nio.charset.StandardCharsets;

import com.example.jmeterdsl.util.driver.DriverManager;

import us.abstracta.jmeter.javadsl.java.DslJsr223Sampler.SamplerScript;
import us.abstracta.jmeter.javadsl.java.DslJsr223Sampler.SamplerVars;

public class GoogleSearchTest {
    public static class googleSearchTest implements SamplerScript, ThreadListener {

        DriverManager driver;

        @Override
        public void runScript(SamplerVars vars) throws Exception {
            driver.getDriver().get(vars.vars.get("url"));
            try {
                driver.getDriver().findElement(By.cssSelector(".sdaf")).sendKeys("test");
            } catch (Exception e) {
                vars.sampleResult.setSuccessful(false);
                vars.sampleResult.setResponseCode("500");
                // Provide a clear error message for debugging
                vars.sampleResult.setResponseMessage("GoogleSearchTest failed: " + e.getMessage());
                // Attach error message as response data (text) for HTML report
                vars.sampleResult.setResponseData(e.getMessage().getBytes(StandardCharsets.UTF_8));
                vars.sampleResult.setDataType(org.apache.jmeter.samplers.SampleResult.TEXT);
                // Capture screenshot and attach to sample result (binary)
            } finally {
                driver.closeDriver();
            }
        }

        @Override
        public void threadStarted() {
            driver = new DriverManager();

        }

        @Override
        public void threadFinished() {
            driver.closeDriver();
        }

    }
}
