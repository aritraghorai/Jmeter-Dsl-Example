package com.example.jmeterdsl.scenarios.google;

import com.example.Test.PerformanceTest;
import com.example.jmeterdsl.scenarios.in.PerformanceScenario;

import us.abstracta.jmeter.javadsl.core.threadgroups.DslThreadGroup;

import static us.abstracta.jmeter.javadsl.JmeterDsl.*;

public class SearchScenario implements PerformanceScenario {

    @Override
    public String getName() {
        return "search";
    }

    @Override
    public DslThreadGroup getThreadGroup(int threads, int iterations, String csvFile) {
        return threadGroup("Search Thread Group", threads, iterations,
                csvDataSet(csvFile),
                jsr223Sampler("Search Sampler", PerformanceTest.seleniumSampler.class));
    }
}
