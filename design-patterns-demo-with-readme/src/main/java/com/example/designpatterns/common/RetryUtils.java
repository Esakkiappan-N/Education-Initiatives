package com.example.designpatterns.common;

import java.util.concurrent.TimeUnit;
import java.util.function.Supplier;
import java.util.logging.Logger;

/**
 * Simple retry utility that supports exponential backoff for transient errors.
 */
public class RetryUtils {
    private static final Logger LOGGER = Logger.getLogger(RetryUtils.class.getName());

    public static <T> T retry(Supplier<T> action, int maxAttempts) {
        int attempts = 0;
        long backoff = 200; // ms
        while (true) {
            attempts++;
            try {
                return action.get();
            } catch (RuntimeException e) {
                if (attempts >= maxAttempts) throw e;
                LOGGER.warning("Transient error: " + e.getMessage() + " - retrying in " + backoff + "ms");
                try {
                    TimeUnit.MILLISECONDS.sleep(backoff);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                    throw new RuntimeException("Retry interrupted", ie);
                }
                backoff *= 2;
            }
        }
    }

    // Overload for Runnable
    public static void retry(Runnable action, int maxAttempts) {
        retry(() -> {
            action.run();
            return true;
        }, maxAttempts);
    }
}
