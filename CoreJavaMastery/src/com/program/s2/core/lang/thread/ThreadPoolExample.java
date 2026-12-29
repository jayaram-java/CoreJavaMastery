package com.program.s2.core.lang.thread;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ThreadPoolExample {

	public static void main(String[] args) {

		// Create 3 worker threads
		ExecutorService executor = Executors.newFixedThreadPool(3);

		// Simulate 10 customers
		for (int i = 1; i <= 10; i++) {

			int customerId = 100 + i;

			executor.submit(() -> {

				System.out.println("Customer " + customerId + " handled by " + Thread.currentThread().getName());

			});
		}

		// Stop accepting new tasks
		executor.shutdown();
	}
}
