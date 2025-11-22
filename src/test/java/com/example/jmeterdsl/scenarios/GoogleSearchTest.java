package com.example.jmeterdsl.scenarios;

import static us.abstracta.jmeter.javadsl.JmeterDsl.*;

import com.example.jmeterdsl.scenarios.in.PerformanceScenario;

import us.abstracta.jmeter.javadsl.core.threadgroups.DslThreadGroup;

public class GoogleSearchTest implements PerformanceScenario {

    @Override
    public DslThreadGroup getThreadGroup(int threads, int iterations, String csvFile) {
        return threadGroup("Google Search Thread Group", threads, iterations,
                csvDataSet(csvFile),
                jsr223Sampler("Google Search Sampler", com.example.Test.GoogleSearchTest.googleSearchTest.class));
    }

    @Override
    public String getName() {
        return "googleSearch";
    }

}
