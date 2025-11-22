package com.example.jmeterdsl.scenarios.in;

import us.abstracta.jmeter.javadsl.core.threadgroups.DslThreadGroup;

public interface PerformanceScenario {
    DslThreadGroup getThreadGroup(int threads, int iterations, String csvFile);

    String getName();
}
