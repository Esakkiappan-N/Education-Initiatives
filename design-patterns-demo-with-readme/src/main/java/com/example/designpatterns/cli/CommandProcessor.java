package com.example.designpatterns.cli;

import com.example.designpatterns.behavioural.observer.ConcreteObserver;
import com.example.designpatterns.behavioural.observer.ConcreteSubject;
import com.example.designpatterns.behavioural.strategy.*;
import com.example.designpatterns.creational.factory.*;
import com.example.designpatterns.creational.builder.*;
import com.example.designpatterns.structural.adapter.*;
import com.example.designpatterns.structural.composite.*;

import java.util.concurrent.*;
import java.util.logging.Logger;

/**
 * Processes commands from a blocking queue using a single-thread executor.
 * Demonstrates defensive checks, exception handling and a simple retry example for transient errors.
 */
public class CommandProcessor {
    private static final Logger LOGGER = Logger.getLogger(CommandProcessor.class.getName());
    private final ExecutorService executor = Executors.newSingleThreadExecutor(r -> {
        Thread t = new Thread(r, "CommandProcessor-Thread");
        t.setDaemon(false);
        return t;
    });
    private BlockingQueue<String> inputQueue;
    private final CountDownLatch finished = new CountDownLatch(1);

    public void setInputQueue(BlockingQueue<String> queue) {
        this.inputQueue = queue;
        startProcessing();
    }

    private void startProcessing() {
        executor.submit(() -> {
            try {
                while (true) {
                    String cmd = inputQueue.take(); // blocks
                    if (cmd == null) continue;
                    if ("exit".equalsIgnoreCase(cmd)) {
                        LOGGER.info("Exit received.");
                        break;
                    }
                    handle(cmd);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                LOGGER.warning("Processor interrupted.");
            } finally {
                shutdownExecutor();
                finished.countDown();
            }
        });
    }

    public void handle(String cmd) {
        try {
            switch (cmd.toLowerCase()) {
                case "help":
                    printHelp();
                    break;
                case "observer":
                    demoObserver();
                    break;
                case "strategy":
                    demoStrategy();
                    break;
                case "factory":
                    demoFactory();
                    break;
                case "builder":
                    demoBuilder();
                    break;
                case "adapter":
                    demoAdapter();
                    break;
                case "composite":
                    demoComposite();
                    break;
                default:
                    LOGGER.info("Unknown command. Type 'help' to see options.");
            }
        } catch (Exception e) {
            LOGGER.severe("Error while handling command '" + cmd + "': " + e.getMessage());
        }
    }

    private void printHelp() {
        LOGGER.info("""Available commands:
                 - help      : show this help
                 - observer  : demo Observer pattern
                 - strategy  : demo Strategy pattern
                 - factory   : demo Factory Method pattern
                 - builder   : demo Builder pattern
                 - adapter   : demo Adapter pattern
                 - composite : demo Composite pattern
                 - exit      : exit application
                """);
    }

    // Behavioral - Observer
    private void demoObserver() {
        LOGGER.info("Demo: Observer pattern");
        ConcreteSubject subject = new ConcreteSubject();
        ConcreteObserver o1 = new ConcreteObserver("Observer-1");
        ConcreteObserver o2 = new ConcreteObserver("Observer-2");
        subject.register(o1);
        subject.register(o2);

        subject.setState("state-1");
        subject.setState("state-2");
        subject.unregister(o1);
        subject.setState("final-state");
    }

    // Behavioral - Strategy
    private void demoStrategy() {
        LOGGER.info("Demo: Strategy pattern");
        StrategyContext context = new StrategyContext(new ConcreteStrategyUpper());
        LOGGER.info(() -> "Apply Upper: " + context.execute("Hello Patterns"));
        context.setStrategy(new ConcreteStrategyReverse());
        LOGGER.info(() -> "Apply Reverse: " + context.execute("Hello Patterns"));
    }

    // Creational - Factory method
    private void demoFactory() {
        LOGGER.info("Demo: Factory Method pattern");
        Creator creator = new ConcreteCreator();
        Product pA = creator.create("A");
        Product pB = creator.create("B");
        LOGGER.info(() -> pA.operation());
        LOGGER.info(() -> pB.operation());

        // transient error simulation with retry for demonstration
        LOGGER.info("Simulating transient product creation with retry...");
        Runnable createTask = () -> {
            try {
                com.example.designpatterns.common.RetryUtils.retry(() -> {
                    Product p = creator.createWithTransientFailure("A"); // may throw
                    LOGGER.info(() -> "Created after retry: " + p.operation());
                }, 3);
            } catch (Exception e) {
                LOGGER.severe("Failed after retries: " + e.getMessage());
            }
        };
        executor.submit(createTask);
    }

    // Creational - Builder
    private void demoBuilder() {
        LOGGER.info("Demo: Builder pattern");
        ComplexBuilder builder = new ConcreteComplexBuilder();
        ComplexObject obj = builder.withPartA("alpha")
                .withPartB(42)
                .withOptionalPart("opt1")
                .build();
        LOGGER.info(() -> "Built object: " + obj);
    }

    // Structural - Adapter
    private void demoAdapter() {
        LOGGER.info("Demo: Adapter pattern");
        Adaptee adaptee = new Adaptee();
        Target adapter = new Adapter(adaptee);
        LOGGER.info(() -> adapter.request("convert-me"));
    }

    // Structural - Composite
    private void demoComposite() {
        LOGGER.info("Demo: Composite pattern");
        Composite root = new Composite("root");
        Leaf leaf1 = new Leaf("leaf-1");
        Leaf leaf2 = new Leaf("leaf-2");
        Composite sub = new Composite("sub");
        sub.add(new Leaf("sub-leaf-1"));
        root.add(leaf1);
        root.add(sub);
        root.add(leaf2);
        LOGGER.info(() -> "Composite render:\n" + root.render(""));
    }

    public void stop() {
        // put exit command to ensure take() unblocks
        try {
            if (inputQueue != null) inputQueue.put("exit");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public void awaitTermination() throws InterruptedException {
        finished.await();
    }

    private void shutdownExecutor() {
        executor.shutdown();
        try {
            if (!executor.awaitTermination(3, TimeUnit.SECONDS)) executor.shutdownNow();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            executor.shutdownNow();
        }
    }
}
