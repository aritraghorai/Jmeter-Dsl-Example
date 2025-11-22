package com.example.Test;

import org.apache.jmeter.testelement.ThreadListener;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import us.abstracta.jmeter.javadsl.java.DslJsr223Sampler.SamplerScript;
import us.abstracta.jmeter.javadsl.java.DslJsr223Sampler.SamplerVars;

public class PerformanceTest {

    public static class seleniumSampler implements SamplerScript, ThreadListener {

        private WebDriver driver;

        @Override
        public void threadStarted() {
            driver = new ChromeDriver(); // you can invoke existing set up logic to reuse it
        }

        @Override
        public void runScript(SamplerVars v) {
            System.out.println("Environment: " + v.vars.get("env"));
            driver.get(v.vars.get("url")); // you can invoke existing selenium script for reuse here
        }

        @Override
        public void threadFinished() {
            driver.close(); // you can invoke existing tear down logic to reuse it
        }

    }

}
