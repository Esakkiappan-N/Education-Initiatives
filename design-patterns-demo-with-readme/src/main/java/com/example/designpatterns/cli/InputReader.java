package com.example.designpatterns.cli;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.logging.Logger;

/**
 * Reads user input from System.in and places commands on a queue.
 * This avoids a hard-coded while(true) loop by using blocking queue take().
 */
public class InputReader {
    private static final Logger LOGGER = Logger.getLogger(InputReader.class.getName());
    private final BlockingQueue<String> queue = new LinkedBlockingQueue<>();
    private final CommandProcessor processor;
    private volatile Thread thread;
    private volatile boolean running = true;

    public InputReader(CommandProcessor processor) {
        this.processor = processor;
        // link processor queue
        processor.setInputQueue(queue);
    }

    public void start() {
        thread = new Thread(this::run, "InputReader-Thread");
        thread.setDaemon(true);
        thread.start();
    }

    private void run() {
        try (BufferedReader br = new BufferedReader(new InputStreamReader(System.in))) {
            LOGGER.info("Type 'help' to see available commands.");
            while (running) {
                String line = br.readLine(); // blocks until input available
                if (line == null) { // EOF
                    stop();
                    break;
                }
                queue.put(line.trim());
                if ("exit".equalsIgnoreCase(line.trim())) {
                    // let processor handle graceful shutdown
                    break;
                }
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            LOGGER.warning("Input reader interrupted.");
        } catch (Exception e) {
            LOGGER.severe("Input reader error: " + e.getMessage());
        }
    }

    public void stop() {
        running = false;
        if (thread != null) thread.interrupt();
    }
}
