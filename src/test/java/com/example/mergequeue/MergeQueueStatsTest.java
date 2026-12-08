package com.example.mergequeue;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.Clock;
import java.util.List;
import org.junit.jupiter.api.Test;

class MergeQueueStatsTest {

    private final MergeQueueStats stats = new MergeQueueStats(new MergeRetryService(Clock.systemUTC()));

    @Test
    void countsRetryablePrs() {
        List<MergeQueuePr> prs = List.of(
                new MergeQueuePr("PR-1", 1, FailureReason.NETWORK),
                new MergeQueuePr("PR-2", 1, FailureReason.MERGE_CONFLICT),
                new MergeQueuePr("PR-3", 2, FailureReason.TIMEOUT));
        assertEquals(2, stats.retryableCount(prs));
    }

    @Test
    void percentIsZeroForEmptyQueue() {
        assertEquals(0, stats.retryablePercent(List.of()));
    }

    @Test
    void findsPrWithMostAttempts() {
        List<MergeQueuePr> prs = List.of(
                new MergeQueuePr("PR-1", 1, FailureReason.NETWORK),
                new MergeQueuePr("PR-2", 2, FailureReason.TIMEOUT));
        assertEquals("PR-2", stats.mostAttempts(prs).id());
    }
}
