package com.example.jmeterdsl.scenarios;

import com.example.Test.PerformanceTest;
import com.example.jmeterdsl.scenarios.in.PerformanceScenario;

import us.abstracta.jmeter.javadsl.core.threadgroups.DslThreadGroup;

import static us.abstracta.jmeter.javadsl.JmeterDsl.*;

public class BrowseScenario implements PerformanceScenario {

    @Override
    public String getName() {
        return "browse";
    }

    @Override
    public DslThreadGroup getThreadGroup(int threads, int iterations, String csvFile) {
        return threadGroup("Browse Thread Group", threads, iterations,
                csvDataSet(csvFile),
                jsr223Sampler("Browse Sampler", PerformanceTest.seleniumSampler.class));
    }
}
