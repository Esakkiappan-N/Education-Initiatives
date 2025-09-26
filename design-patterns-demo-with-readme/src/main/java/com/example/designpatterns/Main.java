package com.example.designpatterns;

import com.example.designpatterns.cli.CommandProcessor;
import com.example.designpatterns.cli.InputReader;

import java.util.logging.Logger;

public class Main {
    private static final Logger LOGGER = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) {
        LOGGER.info("Starting Design Patterns Demo CLI...");

        CommandProcessor processor = new CommandProcessor();
        InputReader reader = new InputReader(processor);

        // start input reader (non-blocking)
        reader.start();

        // register shutdown hook for graceful termination
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            LOGGER.info("Shutdown requested. Stopping CLI...");
            reader.stop();
            processor.stop();
            LOGGER.info("Stopped cleanly.");
        }));

        // The main thread doesn't busy-wait. It blocks until processor finishes.
        try {
            processor.awaitTermination();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            LOGGER.severe("Main interrupted: " + e.getMessage());
        }
    }
}
