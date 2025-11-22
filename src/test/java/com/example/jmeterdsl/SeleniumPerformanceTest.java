package com.example.jmeterdsl;

import org.junit.jupiter.api.Test;
import org.reflections.Reflections;

import com.example.jmeterdsl.scenarios.in.PerformanceScenario;

import us.abstracta.jmeter.javadsl.core.threadgroups.DslThreadGroup;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import static us.abstracta.jmeter.javadsl.JmeterDsl.*;

public class SeleniumPerformanceTest {

    @Test
    public void testPerformance() throws Exception {
        // Read System Properties
        int threads = Integer.parseInt(System.getProperty("threads", "1"));
        int iterations = Integer.parseInt(System.getProperty("iterations", "1"));
        String env = System.getProperty("env", "dev");
        String targetThreadGroups = System.getProperty("threadGroup", "googleSearch");

        String csvFile = "src/test/resources/env_" + env + ".csv";

        // Automatic Scenario Discovery using Reflections
        Reflections reflections = new Reflections("com.example.jmeterdsl.scenarios");
        Set<Class<? extends PerformanceScenario>> scenarioClasses = reflections
                .getSubTypesOf(PerformanceScenario.class);

        List<PerformanceScenario> allScenarios = new ArrayList<>();
        for (Class<? extends PerformanceScenario> scenarioClass : scenarioClasses) {
            try {
                allScenarios.add(scenarioClass.getDeclaredConstructor().newInstance());
            } catch (Exception e) {
                System.err.println("Failed to instantiate scenario: " + scenarioClass.getName());
                e.printStackTrace();
            }
        }

        if (allScenarios.isEmpty()) {
            throw new IllegalStateException(
                    "No PerformanceScenario implementations found in package 'com.example.jmeterdsl.scenarios'");
        }

        // Selection Logic
        List<DslThreadGroup> children = new ArrayList<>();

        // If no specific thread group is requested, run all
        if (targetThreadGroups.isEmpty()) {
            for (PerformanceScenario scenario : allScenarios) {
                children.add(scenario.getThreadGroup(threads, iterations, csvFile));
            }
        } else {
            // Split by comma to allow multiple groups like "search,browse"
            String[] requestedGroups = targetThreadGroups.split(",");
            for (String requestedGroup : requestedGroups) {
                boolean found = false;
                for (PerformanceScenario scenario : allScenarios) {
                    if (scenario.getName().equalsIgnoreCase(requestedGroup.trim())) {
                        children.add(scenario.getThreadGroup(threads, iterations, csvFile));
                        found = true;
                        break;
                    }
                }
                if (!found) {
                    System.err.println("Warning: Unknown thread group '" + requestedGroup + "' ignored.");
                }
            }
        }

        if (children.isEmpty()) {
            throw new IllegalArgumentException("No valid thread groups selected to run.");
        }

        // Run Test Plan
        testPlan(
                children.toArray(new DslThreadGroup[0])).children(
                        htmlReporter("reports"))
                .run();
    }
}
