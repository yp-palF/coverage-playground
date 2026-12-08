package com.example.mergequeue;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.concurrent.ThreadLocalRandom;
import org.junit.jupiter.api.Test;

/**
 * Flaky on purpose: passes or fails at random, about half the time each.
 * Used to see how Codecov Test Analytics detects flaky tests.
 */
class FlakyNetworkTest {

    @Test
    void networkCallSometimesTimesOut() {
        boolean networkWasFast = ThreadLocalRandom.current().nextBoolean();
        assertTrue(networkWasFast, "Simulated network call timed out");
    }
}
